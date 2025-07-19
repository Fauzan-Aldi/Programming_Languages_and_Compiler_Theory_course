package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

import main.ast.nodes.expr.Expr;

public class Return extends Stmt{
    private final Expr value;

    public Return(Expr v){ value=v; }
    public Expr getReturn_value(){ return value; }

    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }
}
