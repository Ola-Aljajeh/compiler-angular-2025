/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;


import syntax.build.Generator;
import syntax.tree.contents.HtmlContent;

public abstract class HtmlAttributeAstNode extends HtmlContentAstNode {
    public String name;

    public void setName(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }

    @Override
    public CodeEmitter generationCode() {

        // Default to textual attribute representation
        return CodeEmitter.of(generate(), "");
    }
}