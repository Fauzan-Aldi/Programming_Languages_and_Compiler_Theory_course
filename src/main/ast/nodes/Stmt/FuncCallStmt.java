package main.ast.nodes.Stmt;

import main.visitor.IVisitor;
import main.ast.nodes.expr.FuncCallExpr;
import main.ast.nodes.expr.FuncCallExpr;


public class FuncCallStmt extends Stmt{
    private FuncCallExpr call;
    public FuncCallStmt(FuncCallExpr c){ call=c; }
    public FuncCallExpr getCall(){ return call; }
    public void setCall(FuncCallExpr c){ call=c; }

    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }
}
