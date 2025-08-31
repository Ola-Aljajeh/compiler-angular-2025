/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.build;

public class CodeEmitter {
    private final String html;
    private final String js;

    public CodeEmitter(String html, String js) {
        this.html = html == null ? "" : html;
        this.js = js == null ? "" : js;
    }

    public static CodeEmitter empty() { return new CodeEmitter("", ""); }
    public static CodeEmitter of(String html, String js) { return new CodeEmitter(html, js); }

    public String html() { return html; }
    public String js() { return js; }

    public CodeEmitter merge(CodeEmitter other) {
        if (other == null) return this;
        String mergedHtml = this.html + other.html;
        String mergedJs = this.js + (other.js.isEmpty() ? "" : (this.js.isEmpty() ? "" : "\n")) + other.js;
        return new CodeEmitter(mergedHtml, mergedJs);
    }
}

