package main.ast.nodes.expr;

import main.visitor.IVisitor;
import main.ast.nodes.expr.AssignmentOp;

public class BinaryExpr extends Expr {
    private final Expr left;
    private final Expr right;
    private final String operator;

    public BinaryExpr(Expr left, Expr right, String operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public BinaryExpr(Expr left, Expr right, AssignmentOp op) {
        this(left, right, op.getOp());
    }

    public Expr getLeft()  { return left; }
    public Expr getRight() { return right; }
    public String getOperator() { return operator; }
    @Override
    public String toString() {
        return  operator ;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}