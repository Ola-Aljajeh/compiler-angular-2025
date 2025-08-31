/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes;

public class ParameterMismatch extends SemanticsIssue{
    public ParameterMismatch(String message, int line, int column) {
        super(message, line, column, ErrorType.PARAMETER_TYPE_MISMATCH);
    }
}
