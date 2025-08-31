/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class ValueAstNode extends ExpressionAstNode {
    private LiteralAstNode literal;
    private ArrayAstNode array;
    private ObjectExpressionAstNode object;


   public LiteralAstNode getLiteral() { return literal; }
    public void setLiteral(LiteralAstNode literal) { this.literal = literal; }
    public ArrayAstNode getArray() { return array; }
    public void setArray(ArrayAstNode array) { this.array = array; }
    public ObjectExpressionAstNode getObject() { return object; }
    public void setObject(ObjectExpressionAstNode object) { this.object = object; }

    public String generate() {
        if (literal != null) return literal.generate();
        if (array != null) return array.generate();
        if (object != null) return object.generate();
        return "";
    }

    @Override
    public CodeEmitter generationCode() {
        if (literal != null) return literal.generationCode();
        if (array != null) return array.generationCode();
        if (object != null) return object.generationCode();
        return CodeEmitter.empty();
    }
}