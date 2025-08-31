/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;
import syntax.tree.components.ComponentProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.*;

public class DecoratorAstNode extends StatementAstNode {
    private  String decoratorType;
    private  Map<String, ComponentPropertyAstNode> properties = new HashMap<>();;
    public DecoratorAstNode() {

    }
    public DecoratorAstNode(String decoratorType) {
        this.decoratorType = decoratorType;
        this.properties = new LinkedHashMap<>();
    }
public void setDecoratorType(String name){
  this.decoratorType=name;
}
    public void addProperty(ComponentPropertyAstNode property) {
        this.properties.put(property.getName(), property);
    }

    public ComponentPropertyAstNode getProperty(String name) {
        return properties.get(name);
    }

    public List<ComponentPropertyAstNode> getProperties() {
        return new ArrayList<>(properties.values());
    }

    public String getDecoratorType() {
        return decoratorType;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("@").append(decoratorType).append("({\n");

        boolean first = true;
        for (ComponentPropertyAstNode prop : properties.values()) {
            if (!first) {
                sb.append(",\n");
            }
            sb.append("  ").append(prop.generate());
            first = false;
        }

        sb.append("\n})");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "DecoratorAstNode{" +
                "type='" + decoratorType + '\'' +
                ", properties=" + properties + '}';
    }

    @Override
    public CodeEmitter generationCode() {
        CodeEmitter cg = CodeEmitter.empty();

        // Extract component properties for HTML generation
        if (properties != null) {
            for (ComponentPropertyAstNode prop : properties.values()) {
                cg = cg.merge(prop.generationCode());
            }
        }
        
        return cg;
    }
}