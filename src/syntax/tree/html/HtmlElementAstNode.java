/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.html;

import java.util.List;

import syntax.build.Generator;
import syntax.tree.attributes.HtmlAttribute;
import syntax.tree.contents.HtmlContent;
import syntax.tree.Directives.NgDirective;

public abstract class HtmlElementAstNode extends HtmlContentAstNode {
    protected String tagName;
    protected List<HtmlAttributeAstNode> attributes;
    protected List<HtmlContentAstNode> children;

    public HtmlElementAstNode(String tagName) {
        this.tagName = tagName;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public List<HtmlAttributeAstNode> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<HtmlAttributeAstNode> attributes) {
        this.attributes = attributes;
    }

    public List<HtmlContentAstNode> getContents() {
        return children;
    }

    public void setContents(List<HtmlContentAstNode> contents) {
        this.children = contents;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<").append(tagName);

        // Generate attributes
        if (attributes != null) {
            for (HtmlAttributeAstNode attr : attributes) {
                String attrCode = attr.generate();
                if (!attrCode.isEmpty()) {
                    sb.append(" ").append(attrCode);
                }
            }
        }

        sb.append(">");

        // Generate children
        if (children != null) {
            for (HtmlContentAstNode child : children) {
                sb.append(child.generate());
            }
        }


        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {
        StringBuilder htmlOut = new StringBuilder();
        StringBuilder jsOut = new StringBuilder();
        
        // Start opening tag
        htmlOut.append("<").append(tagName);
        
        // Handle attributes
        if (attributes != null) {
            for (HtmlAttributeAstNode attr : attributes) {
                // Check if this is an NgDirectiveAstNode (structural directive)
                if (attr instanceof NgDirectiveAstNode) {
                    // For structural directives, we don't add them as attributes
                    // They're handled separately in the directive code generation
                    continue;
                } else {
                    // Handle regular attributes
                    String gen = attr.generate();
                    if (!gen.isEmpty()) {
                        // Clean up Angular-specific syntax for plain HTML
                        gen = gen.replace("[", "").replace("]", "").replace("(", "").replace(")", "")
                                .replace("click", "onclick").replace("\"\"", "\"").replace("\"\"\"", "\"");
                        htmlOut.append(" ").append(gen);
                    }
                }
            }
        }
        
        // Close opening tag
        if (tagName.equals("img")) {
            htmlOut.append("/>\n");
        } else {
            htmlOut.append(">");
        }
        
        // Handle children
        if (children != null) {
            for (HtmlContentAstNode child : children) {
                CodeEmitter childCode = child.generationCode();
                htmlOut.append(childCode.html());
                jsOut.append(childCode.js());
            }
        }
        
        // Close tag if not self-closing
        if (!tagName.equals("img")) {
            htmlOut.append("</").append(tagName).append(">\n");
        }
        
        // Handle structural directives separately
        if (attributes != null) {
            for (HtmlAttributeAstNode attr : attributes) {
                if (attr instanceof NgDirectiveAstNode) {
                    NgDirectiveAstNode ngDir = (NgDirectiveAstNode) attr;
                    CodeEmitter directiveCode = ngDir.generationCode();
                    htmlOut.append(directiveCode.html());
                    jsOut.append(directiveCode.js());
                }
            }
        }
        
        return CodeEmitter.of(htmlOut.toString(), jsOut.toString());
    }
}
