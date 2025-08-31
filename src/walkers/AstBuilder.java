/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package walkers;

import antlr.AngularParser;
import antlr.AngularParserBaseVisitor;
import syntax.Property;
import syntax.tree.*;
import syntax.tree.Directives.NgDirective;
import syntax.tree.statements.*;
import syntax.tree.expressions.*;
import syntax.tree.components.*;
import syntax.tree.attributes.*;
import syntax.tree.html.*;
import syntax.tree.Bindings.*;
import syntax.tree.contents.*;
import syntax.tree.type.*;
import syntax.tree.Utility.*;
import scopes.*;
import scopes.entities.*;

import java.util.*;

/**
 * Base visitor for Angular parser that builds the AST and performs semantic analysis.
 * This visitor extends the ANTLR-generated base visitor and implements the visitor pattern
 * for traversing the AST.
 */
public class AstBuilder extends AngularParserBaseVisitor<Object> {
    public ScopeGraph symbolTable;
    private List<SemanticsIssue> errors;
    private String currentScope;
    private Stack<String> scopeStack;
    private Map<String, String> typeMap;


    public AstBuilder() {
        this.symbolTable = new ScopeGraph();
        this.errors = new ArrayList<>();
        this.currentScope = "global";
        this.scopeStack = new Stack<>();
        this.typeMap = new HashMap<>();

        initializeTypeMap();
    }

    private void initializeTypeMap() {
        typeMap.put("number", "number");
        typeMap.put("string", "string");
        typeMap.put("boolean", "boolean");
        typeMap.put("any", "any");
        typeMap.put("void", "void");
    }

    public List<SemanticsIssue> getErrors() {
        return errors;
    }

    public ScopeGraph getSymbolTable() {
        return symbolTable;
    }

    private void addError(SemanticsIssue error) {
        errors.add(error);
    }

    private void enterScope(String scopeName) {
        symbolTable.enterScope();
        currentScope = scopeName;
        scopeStack.push(scopeName);
    }

    private void exitScope() {
        symbolTable.exitScope();
        scopeStack.pop();
        currentScope = scopeStack.isEmpty() ? "global" : scopeStack.peek();
    }

    private boolean isValidType(String type) {
        return typeMap.containsKey(type) || symbolTable.lookup(type) != null;
    }

    private boolean checkVariableRedeclaration(String name, int line, int column) {
        if (symbolTable.isDefinedInCurrentScope(name)) {
            addError(new DuplicateDeclaration("Variable '" + name + "' already declared in this scope", line, column));
            return true;
        }
        return false;
    }


    @Override
    public ModuleAstNode visitProgram(antlr.AngularParser.ProgramContext ctx) {
        enterScope("global");

        ModuleAstNode program = new ModuleAstNode();
        program.setLine(ctx.getStart().getLine());
        program.setCol(ctx.getStart().getCharPositionInLine());

        List<StatementAstNode> statements = new ArrayList<>();
        for (antlr.AngularParser.StatementContext stmtCtx : ctx.statement()) {
            StatementAstNode stmt = (StatementAstNode) visit(stmtCtx);
            if (stmt != null) {
                statements.add(stmt);
            }
        }
        program.setStatements(statements);

        // symbolTable.print();


        exitScope();
        return program;
    }

    @Override
    public StatementAstNode visitStatement(antlr.AngularParser.StatementContext ctx) {
        StatementAstNode statement = null;

        // Determine the type of statement and visit the appropriate child node
        if (ctx.variableStatement() != null) {
            statement = (StatementAstNode) visit(ctx.variableStatement());
        } else if (ctx.functionDeclaration() != null) {
            statement = (StatementAstNode) visit(ctx.functionDeclaration());
        } else if (ctx.classDeclaration() != null) {
            statement = (StatementAstNode) visit(ctx.classDeclaration());
        } else if (ctx.interfaceDeclaration() != null) {
            statement = (StatementAstNode) visit(ctx.interfaceDeclaration());
        } else if (ctx.importStatement() != null) {
            statement = (StatementAstNode) visit(ctx.importStatement());
        } else if (ctx.exportStatement() != null) {
            statement = (StatementAstNode) visit(ctx.exportStatement());
        } else if (ctx.assignment() != null) {
            statement = (StatementAstNode) visitAssignment(ctx.assignment());
        } else if (ctx.componentDefinition() != null) {
            statement = (StatementAstNode) visitComponentDefinition(ctx.componentDefinition());
        } else if (ctx.decorator() != null) {
            statement = (StatementAstNode) visitDecorator(ctx.decorator());
        }


        return statement;
    }


    @Override
    public VariableDeclarationAstNode visitVariableStatement(antlr.AngularParser.VariableStatementContext ctx) {
        String varName = ctx.Identifier(0).getText();
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();


        VariableDeclarationAstNode varDecl = new VariableDeclarationAstNode();
        varDecl.setLine(line);
        varDecl.setCol(column);
        varDecl.setName(varName);


        String secondIdentifier = "";
        if (ctx.Identifier().size() > 1 && ctx.Identifier(1) != null) {
            secondIdentifier = ctx.Identifier(1).getText();
        }


        String typeName = varDecl.getType() != null ? varDecl.getType().toString() : "any";
        VarBinding symbol = new VarBinding(varName, secondIdentifier, symbolTable.getCurrentScope());
        symbolTable.define(symbol);



        if (ctx.value() != null) {
            ExpressionAstNode initializer = (ExpressionAstNode) visit(ctx.value());
            varDecl.setInitializer(initializer);

        } else if (ctx.array() != null) {
            ExpressionAstNode initializer = (ExpressionAstNode) visit(ctx.array());
            varDecl.setInitializer(initializer);

        } else if (ctx.object() != null) {
            ExpressionAstNode initializer = (ExpressionAstNode) visit(ctx.object());
            varDecl.setInitializer(initializer);
        }

        return varDecl;
    }

    @Override
    public FunctionDeclarationAstNode visitFunctionDeclaration(antlr.AngularParser.FunctionDeclarationContext ctx) {
        String funcName = ctx.Identifier().getText();
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();


        FunctionDeclarationAstNode funcDecl = new FunctionDeclarationAstNode();
        funcDecl.setLine(line);
        funcDecl.setCol(column);
        funcDecl.setName(funcName);


        if (symbolTable.isDefinedInCurrentScope(funcName)) {

            addError(new DuplicateDeclaration(

                    "Function '" + funcName + "' already declared in this scope", line, column));
        } else {
            // Set the return type if specified
            enterScope("function_" + funcName);
            // Add the function to the symbol table
            FuncBinding funcSymbol = new FuncBinding(funcName, "any", symbolTable.getCurrentScope());
            if (ctx.parameterList() != null) {

                ParamBinding s = new ParamBinding(ctx.parameterList().Identifier(0).getText(), ctx.parameterList().Identifier(1).getText(), symbolTable.getCurrentScope(), true);

                funcSymbol.addParameter(s);

                for (AngularParser.CommaParamterListContext d : ctx.parameterList().commaParamterList()
                ) {
                    ParamBinding ssd = new ParamBinding(d.parameterList().Identifier(0).getText(), d.parameterList().Identifier(1).getText(), symbolTable.getCurrentScope(), true);
                    funcSymbol.addParameter(ssd);
                }

            }

            symbolTable.define(funcSymbol);
        }


        if (ctx.parameterList() != null) {
            ArgListAstNode paramList = (ArgListAstNode) visit(ctx.parameterList());
            funcDecl.setParameters(paramList);
        }

        if (ctx.block() != null) {
            BlockAstNode body = (BlockAstNode) visit(ctx.block());
            funcDecl.setBody(body);
        }

        exitScope();
        return funcDecl;
    }

    @Override
    public ClassDeclarationAstNode visitClassDeclaration(antlr.AngularParser.ClassDeclarationContext ctx) {
        String className = ctx.Identifier().getText();
        int line = ctx.getStart().getLine();
        int column = ctx.getStart().getCharPositionInLine();

        // Create the class declaration node
        ClassDeclarationAstNode classDecl = new ClassDeclarationAstNode();
        classDecl.setLine(line);
        classDecl.setCol(column);
        classDecl.setName(className);

        // Check for class redeclaration
        if (symbolTable.isDefinedInCurrentScope(className)) {

            addError(new DuplicateDeclaration("Class '" + className + "' already declared in this scope", line, column));
        } else {
            Binding classSymbol = new TypeBinding(className, "class", symbolTable.getCurrentScope());
            symbolTable.define(classSymbol);
        }

        // Enter class scope
        enterScope("class_" + className);

        // Visit class body members
        List<StatementAstNode> members = new ArrayList<>();
        if (ctx.classBody() != null) {
            for (AngularParser.ClassBodyContext stmtCtx : ctx.classBody()) {
                Object visited = visit(stmtCtx);
                if (visited instanceof StatementAstNode) {
                    members.add((StatementAstNode) visited);
                }

                else if (visited instanceof List<?>) {
                    for (Object item : (List<?>) visited) {
                        if (item instanceof StatementAstNode) {
                            members.add((StatementAstNode) item);
                        }
                    }
                }
            }
        }

        classDecl.setMembers(members);

        // Exit class scope
        exitScope();

        return classDecl;
    }


    @Override
    public ArgListAstNode visitParameterList(antlr.AngularParser.ParameterListContext ctx) {
        ArgListAstNode paramList = new ArgListAstNode();
        paramList.setLine(ctx.getStart().getLine());
        paramList.setCol(ctx.getStart().getCharPositionInLine());

        List<ParameterAstNode> parameters = new ArrayList<>();
        ParameterAstNode first = new ParameterAstNode();

        first.setName(ctx.Identifier(0).getText());
        first.setType(ctx.Identifier(1).getText());
        if (checkVariableRedeclaration(first.getName(), paramList.getLine(), paramList.getCol())) {

            addError(new DuplicateDeclaration("The parameter" + first.getName() + "already defined", paramList.getLine(), paramList.getCol()));
        } else {
            // Add the parameter to the symbol table
            String typeName = first.getType() != null ? first.getType() : "any";
            ParamBinding symbol = new ParamBinding(first.getName(), typeName, symbolTable.getCurrentScope(), true);
            symbolTable.define(symbol);
        }
        parameters.add(first);
        if (ctx.commaParamterList() != null) {
            for (AngularParser.CommaParamterListContext paramCtx : ctx.commaParamterList()) {
                ParameterAstNode p = new ParameterAstNode();
                first.setName(paramCtx.parameterList().Identifier(0).getText());
                first.setType(paramCtx.parameterList().Identifier(1).getText());
                if (checkVariableRedeclaration(p.getName(), paramList.getLine(), paramList.getCol())) {
                    addError(new DuplicateDeclaration("The parameter" + p.getName() + "already defined", paramList.getLine(), paramList.getCol()));


                } else {
                    // Add the parameter to the symbol table
                    String typeName = p.getType() != null ? p.getType() : "any";
                    ParamBinding symbol = new ParamBinding(p.getName(), typeName, symbolTable.getCurrentScope(), true);
                    symbolTable.define(symbol);
                }
                parameters.add(first);
            }
        }
        paramList.getParameters(parameters);

        return paramList;
    }

    @Override
    public Object visitCommaParamterList(AngularParser.CommaParamterListContext ctx) {
        return visitParameterList(ctx.parameterList());
    }

    @Override
    public BlockAstNode visitBlock(antlr.AngularParser.BlockContext ctx) {
        BlockAstNode block = new BlockAstNode();
        block.setLine(ctx.getStart().getLine());
        block.setCol(ctx.getStart().getCharPositionInLine());

        // Enter block scope
        enterScope("block");

        List<StatementAstNode> statements = new ArrayList<>();
        if (ctx.statement() != null) {
            for (antlr.AngularParser.StatementContext stmtCtx : ctx.statement()) {
                StatementAstNode stmt = (StatementAstNode) visit(stmtCtx);
                if (stmt != null) {
                    statements.add(stmt);
                }
            }
        }
        block.setStatement(statements);

        exitScope();

        return block;
    }


    @Override
    public TypeAstNode visitType(antlr.AngularParser.TypeContext ctx) {
        TypeAstNode type = new TypeAstNode();
        type.setLine(ctx.getStart().getLine());
        type.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.Identifier(0) != null) {
            type.setName(ctx.Identifier(0).getText());
        }

        List<TypeAstNode> parameters = new ArrayList<>();
        if (ctx.Identifier(1) != null) {
            TypeAstNode t = new TypeAstNode();

            t.setName(ctx.Identifier(1).getText());
            parameters.add(t);
            if (ctx.commaIdentifier() != null) {
                for (AngularParser.CommaIdentifierContext o : ctx.commaIdentifier()) {
                    TypeAstNode tt = new TypeAstNode();
                    tt.setName(o.Identifier().getText());
                    parameters.add(tt);
                }
            }

        }
        type.setParameters(parameters);
        return type;
    }


    @Override
    public AssignmentStatAstNode visitAssignment(antlr.AngularParser.AssignmentContext ctx) {
        AssignmentStatAstNode assignment = new AssignmentStatAstNode();
        assignment.setLine(ctx.getStart().getLine());
        assignment.setCol(ctx.getStart().getCharPositionInLine());

        // Set the left-hand side (identifier)
        String varName = ctx.Identifier(0) + "." + ctx.Identifier(1);
        assignment.setLeft(varName);

        // Check if the variable is declared
        Binding symbol = symbolTable.lookup(ctx.Identifier(1).getText());

        if (symbol == null) {
            addError(new MissingVariable("Variable '" + ctx.Identifier(1).getText() + "' not declared", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine()));
        }

        // Set the right-hand side (expression)
        if (ctx.expression() != null) {
            ExpressionAstNode value = (ExpressionAstNode) visit(ctx.expression());
            assignment.setRight(value);

            // TypeAstNode checking could be added here
        }


        return assignment;
    }


    @Override
    public HtmlElementAstNode visitHtmlElement(antlr.AngularParser.HtmlElementContext ctx) {
        HtmlElementAstNode element = null;
        if (ctx.divElement() != null) {
            element = visitDivElement(ctx.divElement());
        } else if (ctx.pElement() != null) {
            element = visitPElement(ctx.pElement());
        } else if (ctx.imgElement() != null) {
            element = visitImgElement(ctx.imgElement());
        } else if (ctx.h2Element() != null) {
            element = visitH2Element(ctx.h2Element());
        } else if (ctx.genericElement() != null) {
            element = visitGenericElement(ctx.genericElement());
        }

        return element;
    }

    @Override
    public DivElementAstNode visitDivElement(antlr.AngularParser.DivElementContext ctx) {
        DivElementAstNode div = new DivElementAstNode();
        div.setLine(ctx.getStart().getLine());
        div.setCol(ctx.getStart().getCharPositionInLine());


        if (ctx.htmlContent() != null) {
            List<HtmlContentAstNode> c = new ArrayList<>();
            HtmlContentAstNode content = (HtmlContentAstNode) visitHtmlContent(ctx.htmlContent());
            c.add(content);
            div.setContents(c);
        }


        return div;
    }

    @Override
    public PElementAstNode visitPElement(antlr.AngularParser.PElementContext ctx) {
        PElementAstNode p = new PElementAstNode();
        p.setLine(ctx.getStart().getLine());
        p.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.pAttributes() != null) {
            List<HtmlAttributeAstNode> attributes = new ArrayList<>();
            for (AngularParser.PAttributesContext att : ctx.pAttributes()) {
                HtmlAttributeAstNode d = (HtmlAttributeAstNode) visitPAttributes(att);
                attributes.add(d);
            }
            p.setAttributes(attributes);
        }

        if (ctx.htmlContent() != null) {
            List<HtmlContentAstNode> content = visitHtmlContent(ctx.htmlContent());
            p.setContents(content);
        }


        return p;
    }

    @Override
    public ImgElementAstNode visitImgElement(antlr.AngularParser.ImgElementContext ctx) {
        ImgElementAstNode img = new ImgElementAstNode();
        img.setLine(ctx.getStart().getLine());
        img.setCol(ctx.getStart().getCharPositionInLine());

        List<HtmlAttributeAstNode> attrs = new ArrayList<>();
        for (antlr.AngularParser.ImgAttributesContext attrCtx : ctx.imgAttributes()) {
            HtmlAttributeAstNode attr = visitImgAttributes(attrCtx);
            attrs.add(attr);
        }
        img.setAttributes(attrs);


        return img;
    }

    @Override
    public H2ElementAstNode visitH2Element(antlr.AngularParser.H2ElementContext ctx) {
        H2ElementAstNode h2 = new H2ElementAstNode();
        h2.setLine(ctx.getStart().getLine());
        h2.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.htmlAttributes() != null) {
            List<HtmlAttributeAstNode> attrs = new ArrayList<>();
            for (AngularParser.HtmlAttributesContext att : ctx.htmlAttributes()) {
                HtmlAttributeAstNode h = visitHtmlAttributes(att);
                attrs.add(h);
            }
            h2.setAttributes(attrs);
        }

        if (ctx.htmlContent() != null) {
            List<HtmlContentAstNode> content = visitHtmlContent(ctx.htmlContent());
            h2.setContents(content);
        }


        return h2;
    }

    @Override
    public GenericElementAstNode visitGenericElement(antlr.AngularParser.GenericElementContext ctx) {
        GenericElementAstNode elem = new GenericElementAstNode(ctx.Identifier(0).getText());
        elem.setLine(ctx.getStart().getLine());
        elem.setCol(ctx.getStart().getCharPositionInLine());
        elem.setTagName(ctx.Identifier(0).getText());

        if (ctx.htmlAttributes() != null) {
            List<HtmlAttributeAstNode> attrs = new ArrayList<>();
            for (AngularParser.HtmlAttributesContext att : ctx.htmlAttributes()) {
                HtmlAttributeAstNode h = visitHtmlAttributes(att);
                attrs.add(h);
            }
            elem.setAttributes(attrs);
        }

        if (ctx.htmlContent() != null) {
            List<HtmlContentAstNode> content = visitHtmlContent(ctx.htmlContent());
            elem.setContents(content);
        }


        return elem;
    }


    @Override
    public HtmlAttributeAstNode visitImgAttributes(AngularParser.ImgAttributesContext ctx) {
        HtmlAttributeAstNode attributes = null;
        if (ctx.angularBinding() != null) {
            attributes = visitAngularBinding(ctx.angularBinding());
        } else if (ctx.styleAttribute() != null) {
            attributes = visitStyleAttribute(ctx.styleAttribute());
        } else if (ctx.srcAttribute() != null) {
            attributes = visitSrcAttribute(ctx.srcAttribute());
        } else if (ctx.altAttribute() != null) {
            attributes = visitAltAttribute(ctx.altAttribute());
        }
        return attributes;
    }

    @Override
    public HtmlAttributeAstNode visitDivAttributes(AngularParser.DivAttributesContext ctx) {
        HtmlAttributeAstNode attributes = null;
        if (ctx.angularBinding() != null) {
            attributes = visitAngularBinding(ctx.angularBinding());
        } else if (ctx.styleAttribute() != null) {
            attributes = visitStyleAttribute(ctx.styleAttribute());
        } else if (ctx.angularDirective() != null) {
            attributes = visitAngularDirective(ctx.angularDirective());
        } else if (ctx.angularEvent() != null) {
            attributes = visitAngularEvent(ctx.angularEvent());
        }
        return attributes;
    }

    @Override
    public HtmlAttributeAstNode visitPAttributes(AngularParser.PAttributesContext ctx) {
        HtmlAttributeAstNode attributes = null;
        if (ctx.angularBinding() != null) {
            attributes = visitAngularBinding(ctx.angularBinding());
        } else if (ctx.styleAttribute() != null) {
            attributes = visitStyleAttribute(ctx.styleAttribute());
        } else if (ctx.interpolation() != null) {
            attributes = visitInterpolation(ctx.interpolation());
        }
        return attributes;
    }

    @Override
    public HtmlAttributeAstNode visitH2Attributes(AngularParser.H2AttributesContext ctx) {
        HtmlAttributeAstNode attributes = null;
        if (ctx.angularBinding() != null) {
            attributes = visitAngularBinding(ctx.angularBinding());
        } else if (ctx.styleAttribute() != null) {
            attributes = visitStyleAttribute(ctx.styleAttribute());
        } else if (ctx.interpolation() != null) {
            attributes = visitInterpolation(ctx.interpolation());
        }
        return attributes;
    }


    @Override
    public Object visitCommaComponentProperty(AngularParser.CommaComponentPropertyContext ctx) {
        return super.visitCommaComponentProperty(ctx);
    }

    @Override
    public Object visitArrayElements(AngularParser.ArrayElementsContext ctx) {
        return super.visitArrayElements(ctx);
    }

    @Override
    public Object visitCommaArrayElement(AngularParser.CommaArrayElementContext ctx) {
        return super.visitCommaArrayElement(ctx);
    }

    @Override
    public Object visitCommaProperty(AngularParser.CommaPropertyContext ctx) {
        return super.visitCommaProperty(ctx);
    }

    @Override
    public Object visitClassBody(AngularParser.ClassBodyContext ctx) {
        return super.visitClassBody(ctx);
    }

    @Override
    public Object visitCommaImportSpecifier(AngularParser.CommaImportSpecifierContext ctx) {
        return super.visitCommaImportSpecifier(ctx);
    }

    @Override
    public NgDirectiveAstNode visitNgDirective(AngularParser.NgDirectiveContext ctx) {
        NgDirectiveAstNode ngDirective = new NgDirectiveAstNode();
        ngDirective.setType(ctx.DIRECTIVE().getText().replace("*", ""));
        ngDirective.setExpression(new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", "")));
        return ngDirective;

    }

    @Override
    public Object visitCommaIdentifier(AngularParser.CommaIdentifierContext ctx) {
        return super.visitCommaIdentifier(ctx);
    }

    @Override
    public Object visitCommaExpression(AngularParser.CommaExpressionContext ctx) {
        return super.visitCommaExpression(ctx);
    }

    @Override
    public HtmlAttributeAstNode visitHtmlAttributes(AngularParser.HtmlAttributesContext ctx) {
        HtmlAttributeAstNode attributes = null;
        if (ctx.angularBinding() != null) {
            attributes = visitAngularBinding(ctx.angularBinding());
        } else if (ctx.styleAttribute() != null) {
            attributes = visitStyleAttribute(ctx.styleAttribute());
        } else if (ctx.angularDirective() != null) {
            attributes = visitAngularDirective(ctx.angularDirective());
        } else if (ctx.angularEvent() != null) {
            attributes = visitAngularEvent(ctx.angularEvent());
        } else if (ctx.srcAttribute() != null) {
            attributes = visitSrcAttribute(ctx.srcAttribute());
        } else if (ctx.altAttribute() != null) {
            attributes = visitAltAttribute(ctx.altAttribute());
        } else if (ctx.StringLiteral() != null) {
            StringAttributeAstNode n = new StringAttributeAstNode();
            n.setValue(ctx.StringLiteral().getText().replace("\"", ""));
            attributes = n;

        }
        return attributes;


    }

    @Override
    public AngularBindingAstNode visitAngularBinding(antlr.AngularParser.AngularBindingContext ctx) {
        AngularBindingAstNode binding = new AngularBindingAstNode();
        binding.setLine(ctx.getStart().getLine());
        binding.setCol(ctx.getStart().getCharPositionInLine());
        binding.setProperty(ctx.BINDING().getText().replace("[", "").replace("]", ""));
        // Set the expression
        if (ctx.angularExpression() != null) {
            ExpressionAstNode expression = (ExpressionAstNode) visitAngularExpression(ctx.angularExpression());
            binding.setExpression(expression);

            // Validate the expression
            // Additional semantic checks could be added here
        } else if (ctx.StringLiteral() != null) {
            ExpressionAstNode expression = new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", ""));
            binding.setExpression(expression);

            // Validate the expression
            // Additional semantic checks could be added here
        }

        // Store the Angular binding node in the AST storage


        return binding;
    }

    /**
     * Visit a property binding node
     *
     * @param ctx The parse tree context
     * @return The PropertyBindingAstNode node representing the property binding
     */
    @Override
    public PropertyBindingAstNode visitPropertyBinding(antlr.AngularParser.PropertyBindingContext ctx) {
        PropertyBindingAstNode binding = new PropertyBindingAstNode();
        binding.setLine(ctx.getStart().getLine());
        binding.setCol(ctx.getStart().getCharPositionInLine());

        // Set the property name
        if (ctx.BINDING() != null) {
            binding.setProperty(ctx.BINDING().getText().replace("[", "").replace("]", ""));
        }

        // Set the expression
        if (ctx.StringLiteral() != null) {
            ExpressionAstNode expression = new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", ""));
            binding.setExpression(expression);


        }


        return binding;
    }

    /**
     * Visit a two-way binding node
     *
     * @param ctx The parse tree context
     * @return The TwoWayBindingAstNode node representing the two-way binding
     */
    @Override
    public TwoWayBindingAstNode visitTwoWayBinding(antlr.AngularParser.TwoWayBindingContext ctx) {
        TwoWayBindingAstNode binding = new TwoWayBindingAstNode();
        binding.setLine(ctx.getStart().getLine());
        binding.setCol(ctx.getStart().getCharPositionInLine());

        // Set the property name
        if (ctx.TWO_WAY_BINDING() != null) {
            binding.setProperty(ctx.TWO_WAY_BINDING().getText().replace(")]", "").replace("[(", ""));
        }

        // Set the expression
        if (ctx.StringLiteral() != null) {
            ExpressionAstNode expression = new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", ""));
            binding.setExpression(expression);


        }


        // Store the two-way binding node in the AST storage

        return binding;
    }

    /**
     * Visit an Angular event node
     *
     * @param ctx The parse tree context
     * @return The AngularEventAstNode node representing the Angular event
     */
    @Override
    public AngularEventAstNode visitAngularEvent(antlr.AngularParser.AngularEventContext ctx) {
        AngularEventAstNode event = new AngularEventAstNode();
        event.setLine(ctx.getStart().getLine());
        event.setCol(ctx.getStart().getCharPositionInLine());

        // Set the event name
        if (ctx.CLICK_EVENT() != null) {
            event.setEventName(ctx.CLICK_EVENT().getText().replace("(", "").replace(")", ""));
        }

        // Set the expression
        if (ctx.StringLiteral() != null) {
            String input = ctx.StringLiteral().getText();
            input = input.replace("\"", "");
            String functionName = input.replaceAll("\\(.*", ""); // removes everything after '('
            String paramsString = input.replaceAll(".*\\(", "").replaceAll("\\)", ""); // get string inside parentheses

            // Split parameters by comma
            String[] params = paramsString.trim().isEmpty() ? new String[0] : paramsString.split(",");

            Binding d = symbolTable.lookupG(functionName);

            if (d == null) {

                addError(new MissingFunction("Function   " + functionName + " Not declared", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine()));
            } else if (!symbolTable.checkFunctionParameters(functionName, List.of(params))) {

                addError(new ParameterMismatch("Function   " + functionName + " ParameterAstNode  Mismatch", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine()));

            }
            ExpressionAstNode expression = new StringLiteralAstNode(ctx.StringLiteral().getText());
            event.setHandlerExpression(expression);


        }

        return event;
    }

    /**
     * Visit a component definition node
     *
     * @param ctx The parse tree context
     * @return The ComponentDefinition node representing the component definition
     */
    @Override
    public ComponentStatementAstNode visitComponentDefinition(antlr.AngularParser.ComponentDefinitionContext ctx) {
        ComponentStatementAstNode component = new ComponentStatementAstNode();
        component.setLine(ctx.getStart().getLine());
        component.setCol(ctx.getStart().getCharPositionInLine());
        component.setDecorator(visitDecorator(ctx.decorator()));
        component.setBody(visitBlock(ctx.block()));

        return component;
    }


    @Override
    public ComponentPropertyAstNode visitComponentProperty(antlr.AngularParser.ComponentPropertyContext ctx) {
        ComponentPropertyAstNode property = new ComponentPropertyAstNode();
        property.setLine(ctx.getStart().getLine());
        property.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.SELECTOR() != null) {
            property.setName(ctx.SELECTOR().getText());
            property.setValue(new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", "")));
        } else if (ctx.STYLES() != null) {

        } else if (ctx.STANDALONE() != null) {
            property.setName(ctx.STANDALONE().getText());
            property.setValue(new BooleanLiteralAstNode(ctx.TRUE().getText()));
        } else if (ctx.IMPORTS() != null) {
            property.setName(ctx.IMPORTS().getText());
            property.setValue((ArrayAstNode) visitArray(ctx.array()));
        } else if (ctx.TEMPLATE() != null) {
            property.setName(ctx.TEMPLATE().getText());
            property.setValue((TemplateAstNode) visitTemplate(ctx.template()));
        }


        return property;
    }


    @Override
    public ValueAstNode visitValue(antlr.AngularParser.ValueContext ctx) {
        ValueAstNode value = new ValueAstNode();
        value.setLine(ctx.getStart().getLine());
        value.setCol(ctx.getStart().getCharPositionInLine());

        // Set the value based on the type
        if (ctx.StringLiteral() != null) {
            value.setLiteral(new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", "")));

        } else if (ctx.NumberLiteral() != null) {
            value.setLiteral(new NumberLiteralAstNode(ctx.NumberLiteral().getText()));
        } else if (ctx.BooleanLiteral() != null) {
            value.setLiteral(new NumberLiteralAstNode(ctx.BooleanLiteral().getText()));
        } else if (ctx.array() != null) {
            value.setArray(visitArray(ctx.array()));
        } else if (ctx.object() != null) {
            value.setObject(visitObject(ctx.object()));
        }

        return value;
    }


    @Override
    public ExpressionAstNode visitExpression(antlr.AngularParser.ExpressionContext ctx) {
        ExpressionAstNode expression = null;

        // Set the expression value based on the type
        if (ctx.Identifier() != null) {

            String varName = ctx.Identifier().getText();
            expression = new IdentifierAstNode(varName);

            // Check if the variable is declared
            Binding symbol = symbolTable.lookup(varName);
            if (symbol == null) {
                addError(new MissingVariable("Variable '" + varName + "' not declared", ctx.getStart().getLine(), ctx.getStart().getCharPositionInLine()));
            }
        } else if (ctx.literal() != null) {
            expression = visitLiteral(ctx.literal());
        } else if (ctx.propertyBinding() != null) {
            expression = visitPropertyBinding(ctx.propertyBinding());
        } else if (ctx.ngDirective() != null) {
            expression = visitNgDirective(ctx.ngDirective());
        } else if (ctx.twoWayBinding() != null) {
            expression = visitTwoWayBinding(ctx.twoWayBinding());
        } else if (ctx.expression() != null) {
            expression = visitExpression(ctx.expression());
        }
        // Store the expression node in the AST storage

        if (expression != null) {
            expression.setLine(ctx.getStart().getLine());
            expression.setCol(ctx.getStart().getCharPositionInLine());
        }

        return expression;
    }


    @Override
    public LiteralAstNode visitLiteral(antlr.AngularParser.LiteralContext ctx) {
        LiteralAstNode literal = new LiteralAstNode();
        literal.setLine(ctx.getStart().getLine());
        literal.setCol(ctx.getStart().getCharPositionInLine());

        // Set the literal value based on the type
        if (ctx.StringLiteral() != null) {
            literal.setType("string");
            literal.setValue(ctx.StringLiteral().getText());
        } else if (ctx.NumberLiteral() != null) {
            literal.setType("number");
            literal.setValue(ctx.NumberLiteral().getText());
        } else if (ctx.BooleanLiteral() != null) {
            literal.setType("boolean");
            literal.setValue(ctx.BooleanLiteral().getText());
        }

        // Store the literal node in the AST storage


        return literal;
    }

    // ... [Previous methods like getErrors(), getSymbolTable(), etc.] ...

    @Override
    public DecoratorAstNode visitDecorator(antlr.AngularParser.DecoratorContext ctx) {
        DecoratorAstNode decorator = new DecoratorAstNode();
        decorator.setLine(ctx.getStart().getLine());
        decorator.setCol(ctx.getStart().getCharPositionInLine());
        decorator.setDecoratorType(ctx.AT_COMPONENT().getText().replace("@", ""));
        if (ctx.AT_COMPONENT() != null) {

            if (ctx.componentOptions().componentPropertyList() != null) {
                if (ctx.componentOptions().componentPropertyList().componentProperty().SELECTOR() == null) {
                    addError(new ComponentMismatch("Property Selector not Found",
                            ctx.getStart().getLine(),
                            ctx.getStart().getCharPositionInLine()));
                }
                ComponentPropertyAstNode property = visitComponentProperty(ctx.componentOptions().componentPropertyList().componentProperty());
                decorator.addProperty(property);
                if (ctx.componentOptions().componentPropertyList().commaComponentProperty() != null) {
                    for (AngularParser.CommaComponentPropertyContext p : ctx.componentOptions().componentPropertyList().commaComponentProperty()) {
                        ComponentPropertyAstNode pp = visitComponentProperty(p.componentProperty());
                        decorator.addProperty(pp);
                    }
                }
            }
        }


        return decorator;
    }

    @Override
    public TemplateAstNode visitTemplate(antlr.AngularParser.TemplateContext ctx) {
        TemplateAstNode template = new TemplateAstNode();
        template.setLine(ctx.getStart().getLine());
        template.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.htmlContent() != null) {
            List<HtmlContentAstNode> content = visitHtmlContent(ctx.htmlContent());
            template.setContents(content);
        }


        return template;
    }

    @Override
    public List<HtmlContentAstNode> visitHtmlContent(antlr.AngularParser.HtmlContentContext ctx) {

        List<HtmlContentAstNode> nodes = new ArrayList<>();
        for (antlr.AngularParser.HtmlElementContext elemCtx : ctx.htmlElement()) {
            nodes.add((HtmlContentAstNode) visit(elemCtx));
        }
        for (antlr.AngularParser.InterpolationContext interpCtx : ctx.interpolation()) {
            nodes.add((HtmlContentAstNode) visit(interpCtx));
        }
        for (antlr.AngularParser.AngularDirectiveContext dirCtx : ctx.angularDirective()) {
            nodes.add((HtmlContentAstNode) visit(dirCtx));
        }
        for (antlr.AngularParser.AngularEventContext eventCtx : ctx.angularEvent()) {
            nodes.add((HtmlContentAstNode) visit(eventCtx));
        }
        for (antlr.AngularParser.AngularBindingContext bindCtx : ctx.angularBinding()) {
            nodes.add((HtmlContentAstNode) visit(bindCtx));
        }


        return nodes;
    }


    @Override
    public NgDirectiveAstNode visitAngularDirective(antlr.AngularParser.AngularDirectiveContext ctx) {
        NgDirectiveAstNode directive = new NgDirectiveAstNode();
        directive.setLine(ctx.getStart().getLine());
        directive.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.NG_FOR() != null) {
            directive.setType("ngFor");
            directive.setExpression(new StringLiteralAstNode(ctx.StringLiteral().getText()));
        } else if (ctx.NG_IF() != null) {
            directive.setType("ngIf");
            directive.setExpression(new StringLiteralAstNode(ctx.StringLiteral().getText()));
        }


        return directive;
    }

    @Override
    public InterpolationAstNode visitInterpolation(antlr.AngularParser.InterpolationContext ctx) {
        InterpolationAstNode interpolation = new InterpolationAstNode();
        interpolation.setLine(ctx.getStart().getLine());
        interpolation.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.PROPERTY_BINDING() != null) {
            interpolation.setExpression(new IdentifierAstNode(ctx.PROPERTY_BINDING().getText().replace("{{", "").replace("}}", "")));
        }


        return interpolation;
    }

    @Override
    public ImportStatementAstNode visitImportStatement(antlr.AngularParser.ImportStatementContext ctx) {
        ImportStatementAstNode importStmt = new ImportStatementAstNode();
        importStmt.setLine(ctx.getStart().getLine());
        importStmt.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.importClause() != null) {
            ImportClauseAstNode clause = (ImportClauseAstNode) visitImportClause(ctx.importClause());
            importStmt.setClause(clause);
        }

        if (ctx.StringLiteral() != null) {
            importStmt.setSource(new StringLiteralAstNode(ctx.StringLiteral().getText().replace("\"", "")));
        }


        return importStmt;
    }

    @Override
    public ImportClauseAstNode visitImportClause(antlr.AngularParser.ImportClauseContext ctx) {
        ImportClauseAstNode clause = new ImportClauseAstNode();
        clause.setLine(ctx.getStart().getLine());
        clause.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.Identifier() != null) {
            clause.setDefaultImport(ctx.Identifier().getText());
        } else if (ctx.importSpecifier() != null) {
            List<ImportSpecifierAstNode> ss = new ArrayList<>();
            ImportSpecifierAstNode specs = new ImportSpecifierAstNode();
            specs.setImportedName(ctx.importSpecifier().Identifier().getText());
            ss.add(specs);
            if (ctx.commaImportSpecifier() != null) {
                for (AngularParser.CommaImportSpecifierContext specCtx : ctx.commaImportSpecifier()) {
                    ImportSpecifierAstNode sp = new ImportSpecifierAstNode();
                    sp.setImportedName(ctx.importSpecifier().Identifier().getText());
                    ss.add(sp);
                }
            }
            clause.setNamedImports(ss);
        }


        return clause;
    }

    @Override
    public ImportSpecifierAstNode visitImportSpecifier(antlr.AngularParser.ImportSpecifierContext ctx) {
        ImportSpecifierAstNode spec = new ImportSpecifierAstNode();
        spec.setLine(ctx.getStart().getLine());
        spec.setCol(ctx.getStart().getCharPositionInLine());
        spec.setImportedName(ctx.Identifier().getText());


        return spec;
    }

    @Override
    public ExportStatementAstNode visitExportStatement(antlr.AngularParser.ExportStatementContext ctx) {
        ExportStatementAstNode exportStmt = new ExportStatementAstNode();
        exportStmt.setLine(ctx.getStart().getLine());
        exportStmt.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.variableStatement() != null) {
            exportStmt.setDeclaration((VariableDeclarationAstNode) visit(ctx.variableStatement()));
        } else if (ctx.functionDeclaration() != null) {
            exportStmt.setDeclaration((FunctionDeclarationAstNode) visitFunctionDeclaration(ctx.functionDeclaration()));
        } else if (ctx.classDeclaration() != null) {
            exportStmt.setDeclaration((ClassDeclarationAstNode) visit(ctx.classDeclaration()));
        }

        return exportStmt;
    }

    @Override
    public InterfaceDeclarationAstNode visitInterfaceDeclaration(antlr.AngularParser.InterfaceDeclarationContext ctx) {
        InterfaceDeclarationAstNode interfaceDecl = new InterfaceDeclarationAstNode();
        interfaceDecl.setLine(ctx.getStart().getLine());
        interfaceDecl.setCol(ctx.getStart().getCharPositionInLine());
        interfaceDecl.setName(ctx.Identifier().getText());

        List<InterfaceBodyAstNode> members = new ArrayList<>();
        for (antlr.AngularParser.InterfaceBodyContext bodyCtx : ctx.interfaceBody()) {
            members.add(visitInterfaceBody(bodyCtx));
        }
        interfaceDecl.setMembers(members);


        return interfaceDecl;
    }

    @Override
    public InterfaceBodyAstNode visitInterfaceBody(antlr.AngularParser.InterfaceBodyContext ctx) {
        InterfaceBodyAstNode member = new InterfaceBodyAstNode();
        member.setLine(ctx.getStart().getLine());
        member.setCol(ctx.getStart().getCharPositionInLine());
        member.setName(ctx.Identifier().getText());

        if (ctx.type() != null) {
            member.setType((TypeAstNode) visit(ctx.type()));
        }

        return member;
    }

    @Override
    public ConstructorDeclarationAstNode visitConstructorDeclaration(antlr.AngularParser.ConstructorDeclarationContext ctx) {
        ConstructorDeclarationAstNode constructor = new ConstructorDeclarationAstNode();
        constructor.setLine(ctx.getStart().getLine());
        constructor.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.parameterList() != null) {
            ArgListAstNode params = (ArgListAstNode) visitParameterList(ctx.parameterList());
            constructor.setParameters(params);
        }

        if (ctx.block() != null) {
            BlockAstNode body = (BlockAstNode) visit(ctx.block());
            constructor.setBody(body);
        }


        return constructor;
    }

    @Override
    public ArrayAstNode visitArray(antlr.AngularParser.ArrayContext ctx) {
        ArrayAstNode array = new ArrayAstNode();
        array.setLine(ctx.getStart().getLine());
        array.setCol(ctx.getStart().getCharPositionInLine());

        List<ArrayElementAstNode> elements = new ArrayList<>();
        if (ctx.arrayElements() != null) {
            ArrayElementAstNode u = visitArrayElement(ctx.arrayElements().arrayElement());
            for (AngularParser.CommaArrayElementContext elemCtx : ctx.arrayElements().commaArrayElement()) {
                elements.add((ArrayElementAstNode) visitArrayElement(elemCtx.arrayElement()));
            }
            array.setElements(elements);
        }

        return array;
    }

    @Override
    public ArrayElementAstNode visitArrayElement(antlr.AngularParser.ArrayElementContext ctx) {
        ArrayElementAstNode element = new ArrayElementAstNode();
        element.setLine(ctx.getStart().getLine());
        element.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.object() != null) {
            element.setObject((ObjectExpressionAstNode) visitObject(ctx.object()));
        } else if (ctx.value() != null) {
            element.setValue((ValueAstNode) visit(ctx.value()));
        }


        return element;
    }

    @Override
    public ObjectExpressionAstNode visitObject(antlr.AngularParser.ObjectContext ctx) {
        ObjectExpressionAstNode object = new ObjectExpressionAstNode();
        object.setLine(ctx.getStart().getLine());
        object.setCol(ctx.getStart().getCharPositionInLine());

        List<Property> properties = new ArrayList<>();
        Property x = visitProperty(ctx.property());
        properties.add(x);
        for (AngularParser.CommaPropertyContext propCtx : ctx.commaProperty()) {
            properties.add((Property) visitProperty(propCtx.property()));
        }
        object.setProperties(properties);


        return object;
    }

    @Override
    public Property visitProperty(antlr.AngularParser.PropertyContext ctx) {
        Property property = new Property();
        property.setLine(ctx.getStart().getLine());
        property.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.Identifier() != null) {
            property.setName(ctx.Identifier().getText());
        } else if (ctx.StringLiteral() != null) {
            property.setName(ctx.StringLiteral().getText().replace("\"", ""));
        }

        if (ctx.value() != null) {
            property.setValue((ValueAstNode) visit(ctx.value()));
        }


        return property;
    }

    @Override
    public AngularExpressionAstNode visitAngularExpression(antlr.AngularParser.AngularExpressionContext ctx) {
        AngularExpressionAstNode expr = new AngularExpressionAstNode();
        expr.setLine(ctx.getStart().getLine());
        expr.setCol(ctx.getStart().getCharPositionInLine());
        expr.setBase(ctx.Identifier().getText());

        List<String> dotIdentifiers = new ArrayList<>();
        for (antlr.AngularParser.DotIdentifierContext dotCtx : ctx.dotIdentifier()) {
            dotIdentifiers.add(dotCtx.Identifier().getText());
        }
        expr.setProperties(dotIdentifiers);


        return expr;
    }

    @Override
    public DotIdentifierAstNode visitDotIdentifier(antlr.AngularParser.DotIdentifierContext ctx) {
        DotIdentifierAstNode dotId = new DotIdentifierAstNode();
        dotId.setLine(ctx.getStart().getLine());
        dotId.setCol(ctx.getStart().getCharPositionInLine());
        dotId.setIdentifier(ctx.Identifier().getText());


        return dotId;
    }

    @Override
    public StyleAttributeAstNode visitStyleAttribute(antlr.AngularParser.StyleAttributeContext ctx) {
        StyleAttributeAstNode attr = new StyleAttributeAstNode();
        attr.setLine(ctx.getStart().getLine());
        attr.setCol(ctx.getStart().getCharPositionInLine());

        attr.setValue(ctx.StringLiteral().getText().replace("\"", ""));


        return attr;
    }

    @Override
    public SrcAttributeAstNode visitSrcAttribute(antlr.AngularParser.SrcAttributeContext ctx) {
        SrcAttributeAstNode attr = new SrcAttributeAstNode();
        attr.setLine(ctx.getStart().getLine());
        attr.setCol(ctx.getStart().getCharPositionInLine());

        if (ctx.angularExpression() != null) {
            attr.setExpression(visitAngularExpression(ctx.angularExpression()));
        }


        return attr;
    }

    @Override
    public AltAttributeAstNode visitAltAttribute(antlr.AngularParser.AltAttributeContext ctx) {
        AltAttributeAstNode attr = new AltAttributeAstNode();
        attr.setLine(ctx.getStart().getLine());
        attr.setCol(ctx.getStart().getCharPositionInLine());
        if (ctx.angularExpression() != null) {
            attr.setAttribute(visitAngularExpression(ctx.angularExpression()));
        }
        return attr;
    }

    @Override
    public ExpressionListAstNode visitExpressionList(antlr.AngularParser.ExpressionListContext ctx) {
        List<ExpressionAstNode> e = new ArrayList<>();
        e.add(visitExpression(ctx.expression()));
        if (ctx.commaExpression() != null) {
            for (AngularParser.CommaExpressionContext v : ctx.commaExpression()
            ) {
                e.add(visitExpression(v.expression()));
            }
        }
        ExpressionListAstNode ex = new ExpressionListAstNode();
        ex.setExpressions(e);
        return ex;
    }
}