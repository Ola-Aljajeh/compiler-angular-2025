/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import java.util.List;

import syntax.build.Generator;
import syntax.tree.Node;

public class InterfaceDeclarationAstNode extends AstNode {
    private String name;
    private List<InterfaceBodyAstNode> members;

    // Getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<InterfaceBodyAstNode> getMembers() {
        return members;
    }

    public void setMembers(List<InterfaceBodyAstNode> members) {
        this.members = members;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("export interface ").append(name).append(" {\n");
        for (InterfaceBodyAstNode member : members) {
            sb.append(member.generate()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip interface declarations in plain JS generation
        return CodeEmitter.empty();
    }
}