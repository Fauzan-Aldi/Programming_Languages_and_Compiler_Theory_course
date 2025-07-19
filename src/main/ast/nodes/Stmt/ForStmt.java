package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;


public class ForStmt extends Stmt{
    private final Expr init,cond,update; private final BlockStmt body;
    public ForStmt(Expr i,Expr c,Expr u,BlockStmt b){
        init=i;cond=c;update=u;body=b;

    }
    public Expr getInit(){return init;} public Expr getCond(){return cond;}
    public Expr getUpdate(){return update;} public BlockStmt getBody(){return body;}

    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }
}
