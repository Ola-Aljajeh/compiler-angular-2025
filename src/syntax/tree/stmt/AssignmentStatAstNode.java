/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;


import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public class AssignmentStatAstNode extends StatementAstNode {
    private String left;
    private ExpressionAstNode right;

    public String getLeft() { return left; }
    public void setLeft(String left) { this.left = left; }
    public ExpressionAstNode getRight() { return right; }
    public void setRight(ExpressionAstNode right) { this.right = right; }

    @Override
    public String generate() {

        return left + " = " + right.generate() + ";";
    }

    @Override
    public CodeEmitter generationCode() {

        String js = (left.contains("this.")?left.trim().substring(5,left.length()):left)+ " = " + (right != null ? right.generationCode().js() : "null") + ";";
        return CodeEmitter.of("", js);
    }
    @Override
    public String toString() {
        return "AssignmentStatAstNode{" +
                "left='" + left + '\'' +
                ", right=" + right +
                '}';
    }

}