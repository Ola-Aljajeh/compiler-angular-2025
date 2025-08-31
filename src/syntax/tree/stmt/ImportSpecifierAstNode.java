/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;
import syntax.build.Generator;
import syntax.tree.Node;
public class ImportSpecifierAstNode extends AstNode {
    private String importedName;
    private String localName;  // Optional alias

    // Getters and Setters
    public String getImportedName() {
        return importedName;
    }

    public void setImportedName(String importedName) {
        this.importedName = importedName;
    }

    public String getLocalName() {
        return localName;
    }

    public void setLocalName(String localName) {
        this.localName = localName;
    }

    @Override
    public String generate() {
        return localName != null ?
               importedName + " as " + localName :
               importedName;
    }
    @Override
    public String toString() {
        return "ImportSpecifierAstNode{" +
                "importedName='" + importedName + '\'' +
                (localName != null ? ", localName='" + localName + '\'' : "") +
                '}';
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip import specifiers in plain JS generation
        return CodeEmitter.empty();
    }
}