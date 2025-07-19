package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

import java.util.List;


import main.ast.nodes.expr.Expr;
import java.util.*;

public class WhileStmt extends Stmt{
    private final Expr cond; private final BlockStmt body;
    public WhileStmt(Expr c,BlockStmt b){ cond=c;body=b; }

    public Expr getCond(){ return cond; }
    public BlockStmt getBody(){ return body; }

    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }
}