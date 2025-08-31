/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.contents;


import syntax.build.Generator;
import syntax.tree.attributes.HtmlAttribute;
import syntax.tree.expressions.Expression;

public class InterpolationAstNode extends HtmlAttributeAstNode {
    private ExpressionAstNode expression;
 public ExpressionAstNode getExpression() { return expression; }
    public void setExpression(ExpressionAstNode expression) { this.expression = expression; }
    @Override
    public String generate() {
        return "{{" + expression.generate() + "}}";
    }

    @Override
    public CodeEmitter generationCode() {
        if (expression == null) {
            return CodeEmitter.empty();
        }

        // Generate HTML with ID for JS to populate
        String exprText = expression.generate().replace("{{", "").replace("}}", "").trim();
        String id = "interpolation-" + exprText.replaceAll("[^a-zA-Z0-9]", "");
        
        StringBuilder html = new StringBuilder();
        html.append("<span id=\"").append(id).append("\"></span>");

        // No JavaScript needed here - the parent functions will handle population
        return CodeEmitter.of(html.toString(), "");
    }
}
