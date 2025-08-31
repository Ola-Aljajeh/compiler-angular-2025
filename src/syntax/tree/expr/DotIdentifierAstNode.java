/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class DotIdentifierAstNode extends ExpressionAstNode {
    private String identifier;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    @Override
    public String generate() {
        return "." + identifier;
    }

    @Override
    public CodeEmitter generationCode() {
        return CodeEmitter.of("", "." + identifier);
    }
}