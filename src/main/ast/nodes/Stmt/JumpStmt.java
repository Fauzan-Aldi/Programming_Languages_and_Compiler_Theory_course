package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class JumpStmt extends Stmt {
    public enum Type { BREAK, CONTINUE, RETURN }

    private Type type;
    private Expr returnExpr;

    public JumpStmt() {

    }



    public JumpStmt(Expr returnExpr) {
        this.type = Type.RETURN;
        this.returnExpr = returnExpr;
    }

    public Type getType() {
        return type;
    }
    public void setType(Type type) {
        this.type = type;
    }

    public Expr getReturnExpr() {
        return returnExpr;
    }
    public void setReturnExpr(Expr returnExpr) {
        this.returnExpr = returnExpr;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
