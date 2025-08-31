/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import java.util.List;

import syntax.build.Generator;
import syntax.tree.contents.HtmlContent;

public class TemplateAstNode extends ExpressionAstNode {
    private List<HtmlContentAstNode> contents;

    // Getters and setters

    public List<HtmlContentAstNode> getContents() {
        return contents;
    }

    public void setContents(List<HtmlContentAstNode> contents) {
        this.contents = contents;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("template: `");
        for (HtmlContentAstNode content : contents) {
            sb.append(content.generate());
        }
        sb.append("`");
        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {

        StringBuilder html = new StringBuilder();
        StringBuilder js = new StringBuilder();
        if (contents != null) {
            for (HtmlContentAstNode content : contents) {
                CodeEmitter part = content.generationCode();

                html.append(part.html());
                if (!part.js().isEmpty()) js.append(part.js()).append("\n");
            }
        }
        return CodeEmitter.of(html.toString(), js.toString());
    }
}
