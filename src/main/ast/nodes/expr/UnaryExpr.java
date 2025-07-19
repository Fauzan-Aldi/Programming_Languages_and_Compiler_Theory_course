package main.ast.nodes.expr;

import main.ast.nodes.expr.operator.UnaryOperator;
import main.visitor.IVisitor;

public class UnaryExpr extends Expr {
    private Expr operand;
    private UnaryOperator operator;
    private String text;

    public UnaryExpr(Expr operand, String text) {
        this.operand = operand;
        this.text    = text;
        this.operator = UnaryOperator.fromOp(text);
    }

    public UnaryExpr(Expr operand, UnaryOperator operator) {
        this.operand  = operand;
        this.operator = operator;
        this.text     = operator.getOp();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public Expr getOperand() {
        return operand;
    }

    public void setOperand(Expr operand) {
        this.operand = operand;
    }

    public UnaryOperator getOperator() {
        return operator;
    }

    public void setOperator(UnaryOperator operator) {
        this.operator = operator;
        this.text     = operator.getOp();
    }


    public String getText() {
        return operator.toString();
    }

    public String toString() {
        return operator.toString();
    }


    public void setText(String text) {
        this.text     = text;
        this.operator = UnaryOperator.fromOp(text);
    }
}