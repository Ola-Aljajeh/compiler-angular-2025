/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.components;


import syntax.build.Generator;
import syntax.tree.Node;
import syntax.tree.ParameterList;
import syntax.tree.Utility.Block;

public class ConstructorDeclarationAstNode extends AstNode {
    private ArgListAstNode parameters;
    private BlockAstNode body;

    public ArgListAstNode getParameters() { return parameters; }
    public void setParameters(ArgListAstNode parameters) { this.parameters = parameters; }
    public BlockAstNode getBody() { return body; }
    public void setBody(BlockAstNode body) { this.body = body; }

    @Override
    public String generate() {
        return "constructor(" + parameters.generate() + ") " + body.generate();
    }

    @Override
    public CodeEmitter generationCode() {
        StringBuilder js = new StringBuilder("constructor(");
        if (parameters != null) {
            CodeEmitter paramCode = parameters.generationCode();
            js.append(paramCode.js());
        }
        js.append(") ");
        if (body != null) {
            CodeEmitter bodyCode = body.generationCode();
            js.append(bodyCode.js());
        }
        return CodeEmitter.of("", js.toString());
    }
}