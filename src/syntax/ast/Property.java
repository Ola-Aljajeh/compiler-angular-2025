/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax;

import syntax.build.Generator;
import syntax.tree.Node;
import syntax.tree.expressions.Expression;

public class Property extends AstNode {
    private String name;
    private ExpressionAstNode value;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ExpressionAstNode getValue() { return value; }
    public void setValue(ExpressionAstNode value) { this.value = value; }
    @Override
    public String generate() {
        return name + ": " + value.generate().replace("\"\'","\"").replace("\'\"","\"");
    }

    @Override
    public CodeEmitter generationCode() {
        String propName = name;
        if (name.startsWith("\"") && name.endsWith("\"")) {
            propName = name.substring(1, name.length() - 1);
        }
        return CodeEmitter.of("", propName + ": " + value.generate());
    }
}