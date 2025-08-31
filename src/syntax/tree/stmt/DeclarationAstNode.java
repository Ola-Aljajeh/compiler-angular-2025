/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.tree.Node;

public abstract class DeclarationAstNode extends StatementAstNode {
    private String name;
    private boolean exported;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isExported() {
        return exported;
    }

    public void setExported(boolean exported) {
        this.exported = exported;
    }

    @Override
    public String generate() {
        return (exported ? "export " : "") + generateDeclaration();
    }
    @Override
    public String toString() {
        return  " DeclarationAstNode {"+name + '\'' +
                generateDeclaration()+
                '}';
    }
    protected abstract String generateDeclaration();
}