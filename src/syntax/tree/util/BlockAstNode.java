/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.Utility;

import java.util.ArrayList;
import java.util.List;

import syntax.build.Generator;
import syntax.tree.statements.AssignmentStat;
import  ast.nodes.statements.Statement;
import  ast.nodes.Node;
public class BlockAstNode extends AstNode {
    private List<StatementAstNode> statements;

    public BlockAstNode() {
        this.statements=new ArrayList<StatementAstNode>();
    }
    // Constructor
    public BlockAstNode( List<StatementAstNode> statements) {

        this.statements = statements;
    }

    // Getters and Setters
    public List<StatementAstNode> getStatement() {
        return statements;
    }

    public void setStatement(List<StatementAstNode> statements) {
        this.statements = statements;
    }

    // Add a single member
    public void addMember(StatementAstNode member) {
        this.statements.add(member);
    }

    // Remove a member
    public boolean removeMember(StatementAstNode member) {
        return this.statements.remove(member);
    }


    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (StatementAstNode stmt : statements) {
            sb.append(stmt.generate()).append("\n");

        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {
        StringBuilder js = new StringBuilder();
        CodeEmitter cg = CodeEmitter.empty();
       cg= cg.merge( new CodeEmitter("","{"));
        for (StatementAstNode stmt : statements) {

            cg = cg.merge(stmt.generationCode());
            if(stmt instanceof AssignmentStatAstNode){

                String v=((AssignmentStatAstNode) stmt).getLeft();

                js.append("update").append( v.substring(5,v.length()).substring(0, 1).toUpperCase())
                        .append( v.substring(5,v.length()).substring(1)).append("(); \n");
            }
        }
       cg= cg.merge( new CodeEmitter("",js+"}"));
        return cg;
    }
}