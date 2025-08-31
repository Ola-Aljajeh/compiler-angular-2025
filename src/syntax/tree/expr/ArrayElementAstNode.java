/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class ArrayElementAstNode extends ExpressionAstNode {
    private ValueAstNode value;
    private ObjectExpressionAstNode object;


    // Getters and setters
    public ValueAstNode getValue() { return value; }
    public void setValue(ValueAstNode value) { this.value = value; }
    public ObjectExpressionAstNode getObject() { return object; }
    public void setObject(ObjectExpressionAstNode object) { this.object = object; }

    @Override
    public String generate() {
        if (value != null) {
            return value.generate();
        } else   {
            return object.generate();
        }
    }

    @Override
    public CodeEmitter generationCode() {
        if (value != null) {
            return value.generationCode();
        } else if (object != null) {
            return object.generationCode();
        }
        return CodeEmitter.empty();
    }
}