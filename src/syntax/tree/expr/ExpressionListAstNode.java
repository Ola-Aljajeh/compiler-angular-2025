/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

import java.util.List;

public class ExpressionListAstNode extends ExpressionAstNode {

    List<ExpressionAstNode> expressions;
public ExpressionListAstNode(){}
    public List<ExpressionAstNode> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<ExpressionAstNode> expressions) {
        this.expressions = expressions;
    }

    public ExpressionListAstNode(List<ExpressionAstNode> expressions) {
        this.expressions = expressions;
    }

    @Override
    public String generate() {
        return "";
    }

    @Override
    public CodeEmitter generationCode() {
        if (expressions == null || expressions.isEmpty()) {
            return CodeEmitter.empty();
        }
        
        StringBuilder js = new StringBuilder();
        for (int i = 0; i < expressions.size(); i++) {
            if (i > 0) js.append(", ");
            CodeEmitter exprCode = expressions.get(i).generationCode();
            js.append(exprCode.js().isEmpty() ? exprCode.html() : exprCode.js());
        }
        return CodeEmitter.of("", js.toString());
    }
}
