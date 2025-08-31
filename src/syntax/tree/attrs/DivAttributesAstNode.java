/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

import java.util.List;

import syntax.tree.Directives.NgDirective;

public class DivAttributesAstNode extends HtmlAttributeAstNode{
    private List<NgDirectiveAstNode> directives;
    private List<AngularEventAstNode> events;
    private StyleAttributeAstNode style;

    @Override
    public String generate() {
        return "";
    }
}