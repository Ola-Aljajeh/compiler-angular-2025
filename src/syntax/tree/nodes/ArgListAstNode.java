/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
// ArgList.java
package syntax.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import syntax.build.Generator;
import syntax.tree.Utility.Parameter;

public class ArgListAstNode extends AstNode {
    private List<ParameterAstNode> parameters;
 public    ArgListAstNode(){
     parameters=new  ArrayList<ParameterAstNode>();
 }
public void setParameters(List <ParameterAstNode> parameters) {
         this.parameters = parameters;
 }
 public    List<ParameterAstNode> getParameters(List <ParameterAstNode> parameters) {
   return      this.parameters;
    }
    public String generate() {
        return parameters.stream()
            .map(ParameterAstNode::generate)
            .collect(Collectors.joining(", "));
    }

    @Override
    public CodeEmitter generationCode() {
        if (parameters == null || parameters.isEmpty()) {
            return CodeEmitter.of("", "");
        }
        
        StringBuilder js = new StringBuilder();
        for (int i = 0; i < parameters.size(); i++) {
            if (i > 0) js.append(", ");
            CodeEmitter paramCode = parameters.get(i).generationCode();
            js.append(paramCode.js());
        }
        return CodeEmitter.of("", js.toString());
    }
}