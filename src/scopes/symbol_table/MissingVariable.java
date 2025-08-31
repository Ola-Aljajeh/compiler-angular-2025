/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes;

public class MissingVariable extends  SemanticsIssue{
    public MissingVariable(String message, int line, int column) {
        super(message, line, column, ErrorType.UNDECLARED_VARIABLE);
    }
}
