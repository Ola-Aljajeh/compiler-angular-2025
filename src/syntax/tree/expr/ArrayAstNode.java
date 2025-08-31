/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

import java.util.List;
import java.util.stream.Collectors;

public class ArrayAstNode extends ExpressionAstNode {
    private List<ArrayElementAstNode> elements;
  public List<ArrayElementAstNode> getElements() { return elements; }
    public void setElements(List<ArrayElementAstNode> elements) { this.elements = elements; }
    public String generate() {
        return "[" + elements.stream()
               .map(ArrayElementAstNode::generate)
               .collect(Collectors.joining(", ")) + "]";
    }

    @Override
    public CodeEmitter generationCode() {
        if (elements == null || elements.isEmpty()) {
            return CodeEmitter.of("", "[]");
        }
        
        StringBuilder js = new StringBuilder("[");
        for (int i = 0; i < elements.size(); i++) {
            if (i > 0) js.append(", ");
            CodeEmitter elemCode = elements.get(i).generationCode();
            js.append(elemCode.js().isEmpty() ? elemCode.html() : elemCode.js());
        }
        js.append("]");
        return CodeEmitter.of("", js.toString());
    }
}