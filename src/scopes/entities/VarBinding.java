/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

public class VarBinding extends Binding {
    private boolean isInitialized;

    public VarBinding(String name, String type, int scopeLevel) {
        super(name, type, scopeLevel);
        this.isInitialized = false;
    }

    public void setInitialized(boolean initialized) {
        isInitialized = initialized;
    }

    public boolean isInitialized() {
        return isInitialized;
    }

    @Override
    public boolean isVariable() {
        return true;
    }

    @Override
    public boolean isFunction() {
        return false;
    }

    @Override
    public boolean isComponent() {
        return false;
    }
} 