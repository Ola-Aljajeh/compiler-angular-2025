/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;


import syntax.build.Generator;
import syntax.tree.expressions.Expression;
import syntax.tree.type.Type;

public class VariableDeclarationAstNode extends DeclarationAstNode {
    private TypeAstNode type;
    private ExpressionAstNode initializer;

    // Getters and Setters
    public TypeAstNode getType() {
        return type;
    }

    public void setType(TypeAstNode type) {
        this.type = type;
    }

    public ExpressionAstNode getInitializer() {
        return initializer;
    }

    public void setInitializer(ExpressionAstNode initializer) {
        this.initializer = initializer;
    }

    @Override
    protected String generateDeclaration() {
        return "let " + getName() +
               (type != null ? ": " + type.generate() : "") +
               (initializer != null ? " = " + initializer.generate() : "") + ";";
    }

    @Override
    public CodeEmitter generationCode() {
        String js = "let " + getName() + (initializer != null ? " = " + (initializer.generate().equals("")?"null":initializer.generate()) : "") + ";";
        return CodeEmitter.of("", js);
    }
}