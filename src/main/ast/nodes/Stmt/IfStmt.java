package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

import main.ast.nodes.expr.Expr;
import java.util.*;

public class IfStmt extends Stmt{
    private  Expr cond;
    private  BlockStmt thenBranch;
    private  BlockStmt elseBranch;

    public IfStmt(Expr c,BlockStmt th,BlockStmt el){
        cond=c;thenBranch=th;elseBranch=(el!=null)?el:new BlockStmt();

    }
    public IfStmt(Expr c){ this(c,new BlockStmt(),new BlockStmt()); }

    public void setIfBody(BlockStmt s){ thenBranch = s; }
    public void setElseBody(BlockStmt s){ elseBranch = s; }

    public Expr          getCond(){ return cond; }
    public BlockStmt getThenBranch(){ return thenBranch; }
    public BlockStmt getElseBranch(){ return elseBranch; }

    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }
}
