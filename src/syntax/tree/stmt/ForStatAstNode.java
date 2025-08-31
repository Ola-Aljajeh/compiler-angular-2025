/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.tree.expressions.*;
import syntax.tree.Node;

public class ForStatAstNode extends StatementAstNode {
    private String iterator;
    private ExpressionAstNode collection;
    private AstNode body;

    // Getters and setters

    @Override
    public String generate() {
        return "for (let " + iterator + " of " + collection.generate() + ") " + body.generate();
    }
}