/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.Utility;

import syntax.build.Generator;
import syntax.tree.Node;

public class ParameterAstNode extends AstNode {
    private String name;
    private String type;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String generate() {
        return name + ": " + type;
    }

    @Override
    public CodeEmitter generationCode() {
        // For plain JS, just use the parameter name
        return CodeEmitter.of("", name);
    }
}