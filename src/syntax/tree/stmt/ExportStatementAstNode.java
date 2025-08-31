/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;

public class ExportStatementAstNode extends StatementAstNode {
  private DeclarationAstNode declaration;

    public String generate() {
        return "export " + declaration.generate();
    }
    
    @Override
    public CodeEmitter generationCode() {
        // For plain JS, just generate the declaration without export
        if (declaration != null) {
            return declaration.generationCode();
        }
        return CodeEmitter.empty();
    }
    @Override
    public String toString() {
        return "ExportStatementAstNode{" +
                "declaration=" + (declaration != null ? declaration.toString() : "null") +
                '}';
    }

    public DeclarationAstNode getDeclaration() {
        return declaration;
    }

    public void setDeclaration(DeclarationAstNode declaration) {
        this.declaration = declaration;
    }
}