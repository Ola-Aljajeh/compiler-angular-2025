/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;
import syntax.tree.Utility.Block;

public class ComponentStatementAstNode extends StatementAstNode {
    private DecoratorAstNode decorator;
    private BlockAstNode body;

    // Constructor
    public ComponentStatementAstNode() {

    }
    public ComponentStatementAstNode(DecoratorAstNode decorator, BlockAstNode body) {
        this.decorator = decorator;
        this.body = body;
    }

    // Getter for decorator
    public DecoratorAstNode getDecorator() {
        return decorator;
    }

    // Setter for decorator
    public void setDecorator(DecoratorAstNode decorator) {
        this.decorator = decorator;
    }

    // Getter for body
    public BlockAstNode getBody() {
        return body;
    }

    // Setter for body
    public void setBody(BlockAstNode body) {
        this.body = body;
    }

    // Generate method implementation
    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();

        // Generate decorator code
        if (decorator != null) {
            sb.append(decorator.generate());
        }

        // Generate component body
        if (body != null) {
            sb.append(body.generate());
        }

        return sb.toString();
    }

    @Override
    public CodeEmitter generationCode() {

        CodeEmitter cg = CodeEmitter.empty();
        if (decorator != null) {
            cg = cg.merge(decorator.generationCode());
        }
        if (body != null) {
            cg = cg.merge(body.generationCode());
        }
        return cg;
    }

    // Optional: toString() method for debugging
    @Override
    public String toString() {
        return "ComponentStatementAstNode{" +
                "decorator=" + decorator +
                ", body=" + body +
                '}';
    }
}