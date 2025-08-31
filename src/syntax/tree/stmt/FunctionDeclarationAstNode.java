/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import syntax.build.Generator;
import syntax.tree.ParameterList;
import syntax.tree.Utility.Block;

public class FunctionDeclarationAstNode extends DeclarationAstNode {
    private ArgListAstNode parameters;
    private BlockAstNode body;

    // Getters and Setters
    public ArgListAstNode getParameters() {
        return parameters;
    }

    public void setParameters(ArgListAstNode parameters) {
        this.parameters = parameters;
    }


    public BlockAstNode getBody() {
        return body;
    }

    public void setBody(BlockAstNode body) {
        this.body = body;
    }

    @Override
    protected String generateDeclaration() {
        return "function " + getName() +
               "(" + parameters.generate() +")" +

               " " + body.generate();
    }

    @Override
    public CodeEmitter generationCode() {

        String js = "function " + getName() + "(" + (parameters != null ? parameters.generate().equals("")?"index":"" : "") + ") " + (body != null ? body.generationCode().js() : "{\n}\n");
        return CodeEmitter.of("", js);
    }
}