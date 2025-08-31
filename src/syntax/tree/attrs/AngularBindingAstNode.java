/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public class AngularBindingAstNode extends HtmlAttributeAstNode {
    String name;
    private ExpressionAstNode expression;

    public String getName() { return name; }
     public void setProperty(String name) { this.name = name; }
     public ExpressionAstNode getExpression() { return expression; }
     public void setExpression(ExpressionAstNode expression) { this.expression = expression; }


    @Override
    public String generate() {
        return "[" + name + "]=\"" + expression.generate() + "\"";
    }

    @Override
    public CodeEmitter generationCode() {
        if (name == null || expression == null) return CodeEmitter.empty();
        String attr = name + "=\"" + expression.generate().replace("\"", "&quot;") + "\"";
        return CodeEmitter.of(attr, "");
    }
}