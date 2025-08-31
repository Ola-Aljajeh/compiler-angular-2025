/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.components;

import syntax.tree.expressions.StringLiteral;
import syntax.tree.Node;

public class SelectorPropertyAstNode extends ComponentPropertyAstNode {
    private final StringLiteralAstNode value;

    public SelectorPropertyAstNode(String name, StringLiteralAstNode value) {
        super(name, value);  // Pass both required arguments
        this.value = value;
    }

    // Convenience constructor with fixed "selector" name
    public SelectorPropertyAstNode(StringLiteralAstNode value) {
        this("selector", value);
    }

    public StringLiteralAstNode getValue() {
        return value;
    }

    @Override
    public String generate() {
        return getName() + ": " + value.generate();
    }

    @Override
    public String toString() {
        return "SelectorPropertyAstNode{name=" + getName() + ", value=" + value + "}";
    }
}