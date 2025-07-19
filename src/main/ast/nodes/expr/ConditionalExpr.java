package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class ConditionalExpr extends Expr {
    private final Expr condition;
    private final Expr thenExpr;
    private final Expr elseExpr;

    public ConditionalExpr(Expr condition, Expr thenExpr, Expr elseExpr) {
        this.condition = condition;
        this.thenExpr = thenExpr;
        this.elseExpr = elseExpr;
    }


    public Expr getCondition() {
        return condition;
    }

    public Expr getThenExpr() {
        return thenExpr;
    }

    public Expr getElseExpr() {
        return elseExpr;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
