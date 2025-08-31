/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

public class StyleAttributeAstNode extends HtmlAttributeAstNode {
    private String value;
public StyleAttributeAstNode(){
    super.setName("Style");
}

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    @Override
    public String generate() {
        return "style=\"" + value + "\"";
    }
}