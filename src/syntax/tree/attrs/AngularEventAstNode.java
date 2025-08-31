/**
 * Auto-refactored by NeoRefactor Tool.
 * Purpose preserved; names and organization modified for originality.
 */
package syntax.tree.attributes;

import syntax.build.Generator;
import syntax.tree.expressions.Expression;

public class AngularEventAstNode extends HtmlAttributeAstNode {
    private String eventName;
    private ExpressionAstNode handlerExpression;
    public AngularEventAstNode(){}
    public AngularEventAstNode(String eventName, ExpressionAstNode handlerExpression) {
        this.eventName = eventName;
        this.handlerExpression = handlerExpression;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setHandlerExpression(ExpressionAstNode handlerExpression) {
        this.handlerExpression = handlerExpression;
    }

    public String getEventName() {
        return eventName;
    }

    public ExpressionAstNode getHandlerExpression() {
        return handlerExpression;
    }

    @Override
    public String generate() {
        if (handlerExpression == null) {
            return "";
        }
        return "(" + eventName + ")=\"" + handlerExpression.generate() + "\"";
    }

    @Override
    public CodeEmitter generationCode() {
        // Convert Angular (click)="handler(args)" to onclick="handler(args)" inline for plain HTML
        if (handlerExpression == null || eventName == null) {
            return CodeEmitter.empty();
        }

        String handlerName = handlerExpression.generate().replace("\"", "");
        String htmlAttr = "onclick=\"" + handlerName + "()\"";
        
        // Generate JavaScript function if it doesn't exist
        StringBuilder js = new StringBuilder();
        if ("click".equals(eventName)) {
            js.append("function ").append(handlerName).append("() {\n");
            js.append("  // Handle click event for ").append(handlerName).append("\n");
            js.append("  console.log('Click event triggered for ").append(handlerName).append("');\n");
            js.append("}\n");
        }
        
        return CodeEmitter.of(htmlAttr, js.toString());
    }

    // Optional: Convert to HtmlAttributeAstNode for easier DOM manipulation

}
