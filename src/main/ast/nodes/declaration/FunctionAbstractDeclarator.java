package main.ast.nodes.declaration;

import java.util.List;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

public class FunctionAbstractDeclarator extends Node {
    private final List<VarDec> params;

    public FunctionAbstractDeclarator(List<VarDec> params) { this.params = params; }

    public List<VarDec> getParams() { return params; }

    @Override public <T> T accept(IVisitor<T> v) { return v.visit(this); }
}
