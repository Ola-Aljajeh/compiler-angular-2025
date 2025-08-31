/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.statements;

import java.util.List;
import java.util.stream.Collectors;

import syntax.build.Generator;
import syntax.tree.Node;

public class ImportClauseAstNode extends AstNode {
    private boolean importAll;  // For cases like "import * as name"
    private String defaultImport;  // For default imports
    private List<ImportSpecifierAstNode> namedImports;  // For named imports

    // Getters and Setters
    public boolean isImportAll() {
        return importAll;
    }

    public void setImportAll(boolean importAll) {
        this.importAll = importAll;
    }

    public String getDefaultImport() {
        return defaultImport;
    }

    public void setDefaultImport(String defaultImport) {
        this.defaultImport = defaultImport;
    }

    public List<ImportSpecifierAstNode> getNamedImports() {
        return namedImports;
    }

    public void setNamedImports(List<ImportSpecifierAstNode> namedImports) {
        this.namedImports = namedImports;
    }

    @Override
    public String generate() {
        if (importAll) {
            return "* as " + defaultImport;
        }
        if (defaultImport != null && !namedImports.isEmpty()) {
            return defaultImport + ", " + generateNamedImports();
        }
        if (defaultImport != null) {
            return defaultImport;
        }
        return generateNamedImports();
    }

    private String generateNamedImports() {
        return "{" + namedImports.stream()
               .map(ImportSpecifierAstNode::generate)
               .collect(Collectors.joining(", ")) + "}";
    }

    @Override
    public CodeEmitter generationCode() {
        // Skip import clauses in plain JS generation
        return CodeEmitter.empty();
    }
}