/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;
import syntax.tree.Node;

public abstract class ExpressionAstNode extends AstNode {

    public CodeEmitter generationCode() {
        // Default expressions contribute nothing to plain HTML/JS unless overridden
        return CodeEmitter.empty();
    }
}