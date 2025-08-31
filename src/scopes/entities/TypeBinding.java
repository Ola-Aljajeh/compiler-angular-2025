/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

public class TypeBinding extends  Binding{
    public TypeBinding(String name, String type, int scopeLevel) {
        super(name, type, scopeLevel);
    }

    @Override
    public boolean isVariable() {
        return false;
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
