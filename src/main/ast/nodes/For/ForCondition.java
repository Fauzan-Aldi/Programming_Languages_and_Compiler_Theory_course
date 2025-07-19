package main.ast.nodes.For;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

/**
 * Represents the initialization and condition parts of a for-loop.
 */
public class ForCondition extends Node {

    private ForDec forDec;
    private Expr initExpr;
    private ForExpr forExpr1;
    private ForExpr forExpr2;

    public void setForDec(ForDec forDec) {
        this.forDec = forDec;
    }

    public void setExpr(Expr initExpr) {
        this.initExpr = initExpr;
    }

    public void setForExpr1(ForExpr fx) {
        if (this.forExpr1 == null) {
            this.forExpr1 = fx;
        } else {
            this.forExpr2 = fx;
        }
    }

    public ForDec getForDec() {
        return forDec;
    }

    public Expr getInitExpr() {
        return initExpr;
    }

    public ForExpr getFirstExpr() {
        return forExpr1;
    }

    public ForExpr getSecondExpr() {
        return forExpr2;
    }

    /**
     * Returns either the declaration or the initialization expression,
     * whichever is set.
     */
    public Node getExpr() {
        return (forDec != null) ? forDec : initExpr;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        // Initialization clause
        if (forDec != null) {
            sb.append(forDec.toString());
        } else if (initExpr != null) {
            sb.append(initExpr.toString());
        }

        sb.append(";");

        // Condition expression
        if (forExpr1 != null) {
            sb.append(" ").append(forExpr1.toString());
        }

        sb.append(";");

        // Update expression
        if (forExpr2 != null) {
            sb.append(" ").append(forExpr2.toString());
        }

        return sb.toString();
    }
}
