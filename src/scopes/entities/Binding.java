/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

public abstract class Binding {
    protected String name;
    protected String type;
    protected int scopeLevel;

    public Binding(String name, String type, int scopeLevel) {
        this.name = name;
        this.type = type;
        this.scopeLevel = scopeLevel;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getScopeLevel() {
        return scopeLevel;
    }

    public abstract boolean isVariable();
    public abstract boolean isFunction();
    public abstract boolean isComponent();
} 