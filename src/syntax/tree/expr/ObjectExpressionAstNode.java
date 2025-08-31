/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.Property;
import syntax.build.Generator;

import java.util.List;

public class ObjectExpressionAstNode extends ExpressionAstNode {
    private List<Property> properties;
    public ObjectExpressionAstNode(){}
    public ObjectExpressionAstNode(List<Property> properties) {
        this.properties = properties;
    }

    public List<Property> getProperties() {
        return properties;
    }


    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < properties.size(); i++) {
            sb.append(properties.get(i).generate());
            if (i < properties.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {
        if (properties == null || properties.isEmpty()) {
            return CodeEmitter.of("", "{}");
        }
        
        StringBuilder js = new StringBuilder("{");
        for (int i = 0; i < properties.size(); i++) {
            if (i > 0) js.append(", ");
            CodeEmitter propCode = properties.get(i).generationCode();
            js.append(propCode.js().isEmpty() ? propCode.html() : propCode.js());
        }
        js.append("}");
        return CodeEmitter.of("", js.toString());
    }
}