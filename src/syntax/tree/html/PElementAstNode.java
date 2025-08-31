/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.html;

import syntax.tree.attributes.DivAttributes;
import syntax.tree.attributes.HtmlAttribute;
import syntax.tree.contents.HtmlContent;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class PElementAstNode extends HtmlElementAstNode {
    public PElementAstNode() {
        super("p");  // Initialize with correct tag name
    }

    // Constructor with attributes and content
    public PElementAstNode(List<HtmlAttributeAstNode> attributes, HtmlContentAstNode content) {
        this();
        this.setAttributes(attributes);
        this.setContents(content != null ?
                Collections.singletonList(content) :
                Collections.emptyList());
    }

    // TypeAstNode-safe method to get DivAttributesAstNode specifically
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

    // Don't override getAttributes() - inherit from HtmlElementAstNode

    // Convenience method for single content
    public HtmlContentAstNode getContent() {
        List<HtmlContentAstNode> contents = super.getContents();
        return contents != null && !contents.isEmpty() ? contents.get(0) : null;
    }

    // Convenience method to set single content
    public void setContent(HtmlContentAstNode content) {
        super.setContents(content != null ?
                Collections.singletonList(content) :
                Collections.emptyList());
    }
}