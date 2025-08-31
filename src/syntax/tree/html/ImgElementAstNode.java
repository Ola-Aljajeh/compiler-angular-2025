/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.html;

import syntax.tree.attributes.HtmlAttribute;
import syntax.tree.attributes.ImgAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class ImgElementAstNode extends HtmlElementAstNode {
    public ImgElementAstNode() {
        super("img");  // Use parent class constructor
    }

    // Constructor with attributes
    public ImgElementAstNode(List<HtmlAttributeAstNode> attributes) {
        this();
        this.setAttributes(attributes);
    }

    // TypeAstNode-safe method to get ImgAttributesAstNode specifically
    public List<ImgAttributesAstNode> getImgAttributes() {
        List<HtmlAttributeAstNode> allAttributes = super.getAttributes();
        if (allAttributes == null) {
            return Collections.emptyList();
        }

        List<ImgAttributesAstNode> result = new ArrayList<>();
        for (HtmlAttributeAstNode attr : allAttributes) {
            if (attr instanceof ImgAttributesAstNode) {
                result.add((ImgAttributesAstNode) attr);
            }
        }
        return result;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("<img");
        for (HtmlAttributeAstNode attr : getAttributes()) {
            sb.append(" ").append(attr.generate());
        }
        sb.append(" />");
        return sb.toString();
    }
}