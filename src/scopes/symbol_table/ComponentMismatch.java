/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes;

public class ComponentMismatch extends SemanticsIssue{
    public ComponentMismatch(String message, int line, int column) {
        super(message, line, column, ErrorType.INVALID_COMPONENT_MISMATCH);
    }
}
