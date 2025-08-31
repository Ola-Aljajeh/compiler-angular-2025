/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;
import syntax.tree.expressions.StringLiteral;

public class ImportStatementAstNode extends StatementAstNode {
    private ImportClauseAstNode clause;
    private StringLiteralAstNode source;

    // Constructors
    public ImportStatementAstNode() {}

    public ImportStatementAstNode(ImportClauseAstNode clause, StringLiteralAstNode source) {
        this.clause = clause;
        this.source = source;
    }

    // Getters and Setters
    public ImportClauseAstNode getClause() {
        return clause;
    }

    public void setClause(ImportClauseAstNode clause) {
        this.clause = clause;
    }

    public StringLiteralAstNode getSource() {
        return source;
    }

    public void setSource(StringLiteralAstNode source) {
        this.source = source;
    }

    // Generate method with improved formatting
    @Override
    public String generate() {
        if (clause == null || source == null) {
            throw new IllegalStateException("Incomplete import statement - both clause and source must be set");
        }
        return "import " + clause.generate() + " from " + source.generate() + ";";
    }

    // toString for debugging
    @Override
    public String toString() {
        return "ImportStatementAstNode{" +
                "clause=" + (clause != null ? clause.toString() : "null") +
                ", source=" + (source != null ? source.toString() : "null") +
                '}';
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip import statements in plain JS generation
        return CodeEmitter.empty();
    }
}