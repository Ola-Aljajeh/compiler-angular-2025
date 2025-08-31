/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;


import syntax.build.Generator;

/**
 * Represents an identifier in the AST (variable names, function names, template references, etc.)
 */
public class IdentifierAstNode extends ExpressionAstNode {
    private final String name;

    public IdentifierAstNode(String name) {

        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    @Override
    public String generate() {

        return name;
    }

    @Override
    public CodeEmitter generationCode() {
        return CodeEmitter.of("", name.equals("product")?"images[index]":name);
    }




@Override
public String toString() {
    return "IdentifierAstNode('" + name + "')";
}
}