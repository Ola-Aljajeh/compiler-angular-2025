/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.Bindings;

import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public class PropertyBindingAstNode extends ExpressionAstNode {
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
        return "[" + property + "]=\"" + expression.generate() + "\"";
    }

    @Override
    public CodeEmitter generationCode() {
        if (property == null || expression == null) {
            return CodeEmitter.empty();
        }
        
        String attrValue = expression.generate().replace("\"", "");
        String htmlAttr = property + "=\"" + attrValue + "\"";
        
        // Generate JavaScript to update the attribute dynamically if needed
        StringBuilder js = new StringBuilder();
        if ("src".equals(property) || "alt".equals(property)) {
            js.append("// Property binding for ").append(property).append(": ").append(attrValue).append("\n");
        }
        
        return CodeEmitter.of(htmlAttr, js.toString());
    }
}