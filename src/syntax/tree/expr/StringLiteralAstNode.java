/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class StringLiteralAstNode extends LiteralAstNode {
    // Inherits value field from LiteralAstNode class

    public StringLiteralAstNode(String value) {
        this.setValue(value);
        this.setType("string");
    }

    // Getter is inherited from LiteralAstNode
    // Setter is inherited from LiteralAstNode

    @Override
    public String generate() {
        return "\"" + getValue() + "\"";
    }

    @Override
    public CodeEmitter generationCode() {
        return CodeEmitter.of(getValue(), "");
    }
}