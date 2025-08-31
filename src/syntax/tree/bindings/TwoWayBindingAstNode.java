/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.Bindings;

import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public class TwoWayBindingAstNode extends ExpressionAstNode {
    private String property;
    private ExpressionAstNode expression;

    // Getters and setters

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public ExpressionAstNode getExpression() {
        return expression;
    }

    public void setExpression(ExpressionAstNode expression) {
        this.expression = expression;
    }

    @Override
    public String generate() {
        return "[(" + property + ")]=\"" + expression.generate() + "\"";
    }

    @Override
    public CodeEmitter generationCode() {
        // Simplified: output as plain attribute
        String attr = property + "=\"" + expression.generate().replace("\"", "&quot;") + "\"";
        return CodeEmitter.of(attr, "");
    }
}