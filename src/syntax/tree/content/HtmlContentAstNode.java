/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.contents;

import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public abstract class HtmlContentAstNode extends ExpressionAstNode {
    @Override
    public CodeEmitter generationCode() {
        // Default: use existing generate() as HTML fragment
        return CodeEmitter.of(generate(), "");
    }
}