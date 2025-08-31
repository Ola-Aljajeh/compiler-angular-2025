/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.components;

import java.util.List;

import syntax.tree.expressions.Expression;

public class StylesPropertyAstNode extends ComponentPropertyAstNode {
    private final ExpressionAstNode value;

    // Constructor that matches parent class requirements
    public StylesPropertyAstNode(String name, ExpressionAstNode value) {
        super(name, value);
        this.value = value;
    }

    // Convenience constructor with fixed "styles" name
    public StylesPropertyAstNode(ExpressionAstNode value) {
        this("styles", value);
    }


    public ExpressionAstNode getValue() {
        return value;
    }

    @Override
    public String generate() {
        if (value == null ) {
            return "styles: []";
        }
        return "styles: ['" + value + "']";
    }

    @Override
    public String toString() {
        return "StylesPropertyAstNode{name=" + getName() + ", value='" + value.toString() + "'}";
    }
}