/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.components;

import syntax.build.Generator;
import syntax.tree.Node;
import syntax.tree.expressions.Expression;

public class ComponentPropertyAstNode extends AstNode {
    private  String name;
    private ExpressionAstNode value;
    public ComponentPropertyAstNode() {

    }
    public ComponentPropertyAstNode(String name, ExpressionAstNode value) {
        this.name = name;
        this.value = value;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setValue(ExpressionAstNode value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String generate() {
        return name + ": " + value.generate();
    }

    @Override
    public CodeEmitter generationCode() {

        if (value == null) return CodeEmitter.empty();
        
        // Handle different component property types
        if ("template".equals(name)) {

            // TemplateAstNode generates HTML
            return value.generationCode();
        } else if ("selector".equals(name) || "standalone".equals(name) || "imports".equals(name) || "styles".equals(name)) {
            // These properties don't generate visible HTML/JS
            return CodeEmitter.empty();
        } else {
            // Other properties generate JS
            return CodeEmitter.of("", value.generate());
        }
    }
}