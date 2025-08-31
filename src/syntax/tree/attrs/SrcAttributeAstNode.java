/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

import syntax.tree.expressions.AngularExpression;

public class SrcAttributeAstNode extends ImgAttributesAstNode {
    private AngularExpressionAstNode expression;
    public  SrcAttributeAstNode(){
        super.setName("Src");
    }
    public AngularExpressionAstNode getExpression() { return expression; }
    public void setExpression(AngularExpressionAstNode expression) { this.expression = expression; }

    @Override
    public String generate() {
        return "src=\"" + expression.generate() + "\"";
    }
}