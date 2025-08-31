/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.html;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import syntax.tree.attributes.DivAttributes;
import syntax.tree.attributes.HtmlAttribute;

public class DivElementAstNode extends HtmlElementAstNode {
    public DivElementAstNode() {
        super("div");
    }

    // Safe way to get DivAttributesAstNode
    public List<DivAttributesAstNode> getDivAttributes() {
        List<HtmlAttributeAstNode> allAttributes = super.getAttributes();
        if (allAttributes == null) {
            return Collections.emptyList();
        }

        List<DivAttributesAstNode> result = new ArrayList<>();
        for (HtmlAttributeAstNode attr : allAttributes) {
            if (attr instanceof DivAttributesAstNode) {
                result.add((DivAttributesAstNode) attr);
            }
        }
        return result;
    }

    // Safe way to set DivAttributesAstNode
    public void setDivAttributes(List<DivAttributesAstNode> attributes) {
        super.setAttributes(new ArrayList<HtmlAttributeAstNode>(attributes));
    }
}