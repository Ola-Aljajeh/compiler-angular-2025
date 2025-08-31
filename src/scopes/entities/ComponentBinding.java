/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package scopes.entities;

public class ComponentBinding extends Binding {
    private String selector;
    private String templateUrl;
    private String styleUrls;

    public ComponentBinding(String name, String selector, int scopeLevel) {
        super(name, "component", scopeLevel);
        this.selector = selector;
    }

    public String getSelector() {
        return selector;
    }

    public void setTemplateUrl(String templateUrl) {
        this.templateUrl = templateUrl;
    }

    public String getTemplateUrl() {
        return templateUrl;
    }

    public void setStyleUrls(String styleUrls) {
        this.styleUrls = styleUrls;
    }

    public String getStyleUrls() {
        return styleUrls;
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
        return true;
    }
} 