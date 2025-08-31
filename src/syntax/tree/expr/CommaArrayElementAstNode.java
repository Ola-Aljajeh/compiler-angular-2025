/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class CommaArrayElementAstNode extends ExpressionAstNode {
    private ArrayElementAstNode element;


    public ArrayElementAstNode getElement() { return element; }
    public void setElement(ArrayElementAstNode element) { this.element = element; }
    @Override
    public String generate() {
        return ", " + element.generate();
    }

    @Override
    public CodeEmitter generationCode() {
        if (element != null) {
            CodeEmitter elemCode = element.generationCode();
            return CodeEmitter.of("", ", " + (elemCode.js().isEmpty() ? elemCode.html() : elemCode.js()));
        }
        return CodeEmitter.empty();
    }
}