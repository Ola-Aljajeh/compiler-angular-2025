/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.type;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import syntax.build.Generator;
import syntax.tree.Node;

public class TypeAstNode extends AstNode {
    private String name;
    private List<TypeAstNode> genericParameters;
   public TypeAstNode(){
        genericParameters=new ArrayList<TypeAstNode>();
    }
       public String getName() { return name; }
       public void setName(String name) { this.name = name; }

    public List<TypeAstNode> getParameters() { return genericParameters; }
    public void setParameters( List<TypeAstNode> genericParameters ) { this.genericParameters = genericParameters; }
    @Override
    public String generate() {
        if (genericParameters.isEmpty()) {
            return name;
        }
        return name + "<" + genericParameters.stream().map(TypeAstNode::generate).collect(Collectors.joining(", ")) + ">";
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip type annotations in plain JS generation
        return CodeEmitter.empty();
    }
}