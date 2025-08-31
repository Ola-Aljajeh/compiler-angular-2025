/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

public class ParamBinding extends VarBinding {
    private boolean isOptional;

    public ParamBinding(String name, String type, int scopeLevel, boolean isOptional) {
        super(name, type, scopeLevel);
        this.isOptional = isOptional;
    }

    public boolean isOptional() {
        return isOptional;
    }
} 