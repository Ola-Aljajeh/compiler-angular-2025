/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
import antlr.AngularLexer;
import antlr.AngularParser;
import syntax.build.Generator;
import syntax.tree.Program;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import scopes.SemanticError;
import walkers.BaseVisitor;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import static org.antlr.v4.runtime.CharStreams.fromFileName;


public class Driver {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";

    private String message;
    public static void main(String[] args) throws IOException {
        String source = "test/test.txt";
        CharStream charStream = fromFileName(source);
        AngularLexer lexer = new AngularLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AngularParser parser = new AngularParser(tokens);
        ParseTree ast = parser.program();
        AstBuilder baseVisitor = new AstBuilder();
        ModuleAstNode program = (ModuleAstNode) baseVisitor.visit(ast);
        // Logger.info(program.generate());
        // baseVisitor.symbolTable.print();

        CodeEmitter cg = program.generationCode();

        try (PrintWriter html = new PrintWriter(new FileWriter("output/index.html"));
             PrintWriter js = new PrintWriter(new FileWriter("output/script.js"))) {
            html.print(cg.html());
            js.print(cg.js());
        }
        try {
        PrintWriter writer = new PrintWriter(new FileWriter("error.log"));
        for (SemanticsIssue error:  baseVisitor.getErrors()) {
            Logger.info(RED + error.toString() + RESET);
            writer.append(error.toString()).append("\n");
        }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
