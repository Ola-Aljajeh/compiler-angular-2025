/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;

import java.util.ArrayList;
import java.util.List;


public class ClassDeclarationAstNode extends DeclarationAstNode {
    private List<StatementAstNode> members;

    public ClassDeclarationAstNode() {
    this.members=new ArrayList<StatementAstNode>();
    }
    // Constructor
    public ClassDeclarationAstNode(String name, boolean isExported, List<StatementAstNode> members) {
        super.setName(name);
        super.setExported(isExported);
        this.members = members;
    }

    // Getters and Setters
    public List<StatementAstNode> getMembers() {
        return members;
    }

    public void setMembers(List<StatementAstNode> members) {
        this.members = members;
    }

    // Add a single member
    public void addMember(StatementAstNode member) {
        this.members.add(member);
    }

    // Remove a member
    public boolean removeMember(StatementAstNode member) {
        return this.members.remove(member);
    }

    @Override
    protected String generateDeclaration() {
        StringBuilder sb = new StringBuilder();

        // Add export modifier if needed
        if (isExported()) {
            sb.append("export ");
        }

        // Class declaration
        sb.append("class ").append(getName()).append(" {\n");

        // Class members
        for (StatementAstNode member : members) {
            // Indent each member
            sb.append("    ").append(member.generate().replace("\n", "\n    ")).append("\n");
        }

        sb.append("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return "ClassDeclarationAstNode{" +
                "name='" + getName() + '\'' +
                ", isExported=" + isExported() +
                ", members=" + members + '}';
    }

    @Override
    public CodeEmitter generationCode() {
        StringBuilder js = new StringBuilder();

        
        if (members != null) {
            for (StatementAstNode member : members) {
                CodeEmitter memberCode = member.generationCode();
                if (!memberCode.js().isEmpty()) {
                    js.append("    ").append(memberCode.js().replace("\n", "\n    ")).append("\n");
                }
            }
        }
        
        js.append("\n");
        return CodeEmitter.of("", js.toString());
    }
}