package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class UnaryOperator extends Expr {
    private final String op;

    public UnaryOperator(String op) {
        this.op = op;
    }

    public String getOp() {
        return op;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
