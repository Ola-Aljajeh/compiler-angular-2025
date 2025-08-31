/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes;

import scopes.entities.*;
import java.util.*;

public class ScopeGraph {
    private Map<String, Binding> symbols;
    private int currentScope;
    private List<Map<String, Binding>> scopes;

    public ScopeGraph() {
        this.symbols = new HashMap<>();
        this.currentScope = 0;
        this.scopes = new ArrayList<>();
        this.scopes.add(new HashMap<>()); // Global scope
    }

    public void enterScope() {
        currentScope++;
        scopes.add(new HashMap<>());
    }

    public void exitScope() {
        if (currentScope > 0) {

            currentScope--;
        }
    }

    public void define(Binding symbol) {
        scopes.get(currentScope).put(symbol.getName(), symbol);
    }

    public Binding lookup(String name) {
        for (int i = currentScope; i >= 0; i--) {
            Binding symbol = scopes.get(i).get(name);
            if (symbol != null) {
                return symbol;
            }
        }
        return null;
    }
    public Binding lookupG(String name) {
        for (Map<String, Binding> scope : scopes) {
            Binding symbol = scope.get(name);
            if (symbol != null) {
                return symbol;
            }
        }
        return null;
    }
    public boolean isDefinedInCurrentScope(String name) {
        return scopes.get(currentScope).containsKey(name);
    }

    public int getCurrentScope() {
        return currentScope;
    }

    // Semantic error checking methods
    public boolean checkVariableDeclaration(String name) {
        return lookup(name) != null && lookup(name).isVariable();
    }

    public boolean checkFunctionDeclaration(String name) {
        return lookup(name) != null && lookup(name).isFunction();
    }

    public boolean checkComponentSelector(String selector) {
        for (Map<String, Binding> scope : scopes) {
            for (Binding symbol : scope.values()) {
                if (symbol.isComponent()) {
                    ComponentBinding component = (ComponentBinding) symbol;
                    if (component.getSelector().equals(selector)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean checkFunctionParameters(String functionName, List<String> paramTypes) {
        Binding symbol = lookupG(functionName);


        if (symbol != null && symbol.isFunction()) {
            FuncBinding function = (FuncBinding) symbol;
            List<ParamBinding> parameters = function.getParameters();
//            Logger.info(paramTypes.size());
//            System.out.print(parameters.size());
            if (parameters.size() != paramTypes.size()) {

                return false;
            }


            return true;
        }
        return false;
    }

    public void print() {
        Logger.info("\n========== SYMBOL TABLE ==========\n");
        for (int i = 0; i < scopes.size(); i++) {
            Logger.info(" Scope Level: " + i);
            Logger.info("--------------------------------------------");
            System.out.printf("%-15s %-15s %-15s\n", "Name", "TypeAstNode", "Details");

            Map<String, Binding> scope = scopes.get(i);
            for (Binding symbol : scope.values()) {
                String name = symbol.getName();
                String type = symbol.getType();
                String details = "";

                if (symbol instanceof VarBinding var) {
                    details = "initialized=" + var.isInitialized();
                } else if (symbol instanceof FuncBinding func) {
                    String params = func.getParameters().stream()
                            .map(p -> p.getName() + ":" + p.getType() + (p.isOptional() ? "?" : ""))
                            .reduce((a, b) -> a + ", " + b).orElse("no params");
                    details = "returns=" + func.getReturnType() + ", params=[" + params + "]";
                } else if (symbol instanceof ComponentBinding comp) {
                    details = "selector=" + comp.getSelector();
                    if (comp.getTemplateUrl() != null)
                        details += ", templateUrl=" + comp.getTemplateUrl();
                    if (comp.getStyleUrls() != null)
                        details += ", styleUrls=" + comp.getStyleUrls();
                } else if (symbol instanceof TypeBinding) {
                    details = "class declaration";
                }

                System.out.printf("%-15s %-15s %-15s\n", name, type, details);
            }

            Logger.info("--------------------------------------------\n");
        }

        Logger.info("============================================\n");
    }



} 