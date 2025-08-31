/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.expressions;

import syntax.build.Generator;

public class LiteralAstNode extends ExpressionAstNode {
    private String value;
    private String type; // "string", "number", "boolean"


    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String generate() {
        if (type.equals("string")) {
            return "\"" + value.toString() + "\"";
        }
        return value.toString();
    }

    @Override
    public CodeEmitter generationCode() {
        if (type.equals("string")) {
            return CodeEmitter.of("", "\"" + value.toString() + "\"");
        }
        return CodeEmitter.of("", value.toString());
    }
}