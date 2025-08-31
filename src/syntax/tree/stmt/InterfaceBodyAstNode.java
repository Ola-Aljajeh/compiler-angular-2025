/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;
import syntax.tree.Node;
import syntax.tree.type.Type;

public class InterfaceBodyAstNode extends AstNode {
    private String name;
    private TypeAstNode type;
    public InterfaceBodyAstNode() {}
    // Constructor
    public InterfaceBodyAstNode(String name, TypeAstNode type) {
        this.name = name;
        this.type = type;
    }

    // Getters
    public String getName() {
        return name;
    }

    public TypeAstNode getType() {
        return type;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setType(TypeAstNode type) {
        this.type = type;
    }

    // Generates the TypeScript interface member declaration
    public String generate() {
        return name + ": " + type.generate() + ";";
    }

    // toString for debugging
    @Override
    public String toString() {
        return "InterfaceBodyAstNode{" +
                "name='" + name + '\'' +
                ", type=" + type +
                '}';
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip interface body in plain JS generation
        return CodeEmitter.empty();
    }
}