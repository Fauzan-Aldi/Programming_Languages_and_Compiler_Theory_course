package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class AssignExpr extends Expr {
    private Expr left;
    private String operator;
    private Expr right;

    public AssignExpr(Expr left, String operator, Expr right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public Expr getLeft() {
        return left;
    }

    public String getOperator() {
        if (operator != null && operator.length() > 1 && operator.endsWith("=")) {
            return operator.substring(0, operator.length() - 1);
        }
        return "=";
    }

    public Expr getRight() {
        return right;
    }

    @Override
    public String toString() {

        // for augmented assignments (+=, *=, etc.), show the operator
        return right.toString();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
