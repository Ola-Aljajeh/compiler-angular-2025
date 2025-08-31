/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree;

import syntax.build.Generator;

public abstract class AstNode {
    private int line;
    private int col;

    public void setLine(int line) { this.line = line; }
    public void setCol(int col) { this.col = col; }
    public int getLine() { return line; }
    public int getCol() { return col; }

    public abstract String generate();

    // New code generation API for producing plain HTML and JS
    public CodeEmitter generationCode() {
        return CodeEmitter.empty();
    }
}