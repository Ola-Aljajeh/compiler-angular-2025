/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

import syntax.tree.expressions.AngularExpression;


public class AltAttributeAstNode extends HtmlAttributeAstNode {
    private   String staticValue;
    private  AngularExpressionAstNode angularExpression;
    private  boolean isStatic;

    // Constructor for static alt text
  public   AltAttributeAstNode(){
        isStatic=false;
    }
    // Constructor for dynamic Angular expression
    public AltAttributeAstNode(AngularExpressionAstNode angularExpression) {

        this.staticValue = null;
        this.angularExpression = angularExpression;
        this.isStatic = false;
    }


    public void setAttribute(AngularExpressionAstNode angularExpression) {

        this.staticValue = null;
        this.angularExpression = angularExpression;
        this.isStatic = false;
    }
    @Override
    public String generate() {
        if (isStatic) {
            return "alt=\"" + escapeHtml(staticValue) + "\"";
        }
        return "[alt]=\"" + angularExpression.generate() + "\"";
    }



    private String escapeHtml(String input) {
        return input.replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}