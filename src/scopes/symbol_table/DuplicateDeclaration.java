/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes;

public class DuplicateDeclaration extends SemanticsIssue{
    public DuplicateDeclaration(String message, int line, int column) {
        super(message, line, column, ErrorType.ALREADY_DECLARED);
    }
}
