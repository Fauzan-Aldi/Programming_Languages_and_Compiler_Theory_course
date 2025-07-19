package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.ast.nodes.expr.AssignExpr;
import main.visitor.IVisitor;

public class ExprStmt extends Stmt {
    private  Expr expr;

    public ExprStmt(Expr expr) {
        this.expr = expr;
    }
    public ExprStmt() { }

    public void setExpr(Expr e) { this.expr = e; }

    public Expr getExpr() {
        return expr;
    }



    public Expr getRight() {
        if (expr instanceof AssignExpr) {
            AssignExpr assign = (AssignExpr) expr;
            if ("=".equals(assign.getOperator())) {
                return assign.getRight();
            }
        }
        return expr;
    }

    @Override
    public String toString() {
        return getRight().toString();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
