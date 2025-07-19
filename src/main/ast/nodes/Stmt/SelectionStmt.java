package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class SelectionStmt extends Stmt {

    private final Expr       condition;
    private final CompoundStmt  thenStmt;
    private Stmt        elseStmt;
    private int              elseLine;

    public SelectionStmt(Expr cond, CompoundStmt thenS) {
        this.condition = cond;
        this.thenStmt  = thenS;
    }

    public void setElseStmt(Stmt s) { this.elseStmt = s;
    }
    public void setElseLine(int l)       { this.elseLine = l; }

    public Expr      getCondition() { return condition; }
    public CompoundStmt getThenStmt()  { return thenStmt; }
    public Stmt getElseStmt()  { return elseStmt; }
    public int       getElseLine()  { return elseLine; }
    public String toString(){return "IF";}
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }



}
