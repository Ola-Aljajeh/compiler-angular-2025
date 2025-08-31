/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

import java.util.ArrayList;
import java.util.List;

public class FuncBinding extends Binding {
    private List<ParamBinding> parameters;
    private String returnType;
    private boolean hasReturnStatement;

    public FuncBinding(String name, String returnType, int scopeLevel) {
        super(name, "function", scopeLevel);
        this.parameters = new ArrayList<>();
        this.returnType = returnType;
        this.hasReturnStatement = false;
    }

    public void addParameter(ParamBinding param) {
        parameters.add(param);
    }

    public List<ParamBinding> getParameters() {
        return parameters;
    }

    public String getReturnType() {
        return returnType;
    }

    public void setHasReturnStatement(boolean hasReturn) {
        this.hasReturnStatement = hasReturn;
    }

    public boolean hasReturnStatement() {
        return hasReturnStatement;
    }

    @Override
    public boolean isVariable() {
        return false;
    }

    @Override
    public boolean isFunction() {
        return true;
    }

    @Override
    public boolean isComponent() {
        return false;
    }
} 