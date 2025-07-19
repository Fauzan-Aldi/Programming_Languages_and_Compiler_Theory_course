package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class ArrayAbstractDeclarator extends Node {
    private final Expr size;

    public ArrayAbstractDeclarator(Expr size) { this.size = size; }

    public Expr getSize() { return size; }

    @Override public <T> T accept(IVisitor<T> v) { return v.visit(this); }
}
