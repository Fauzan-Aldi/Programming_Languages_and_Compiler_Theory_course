package main.ast.nodes.expr;

import main.ast.nodes.Node;
import main.ast.nodes.expr.ArgExpr;
import main.visitor.IVisitor;
import org.antlr.runtime.Token;

public abstract class Expr extends Node {

    protected Expr() { super(); }

    protected Expr(int line, int column) { super(line, column); }

    protected Expr(Token token) {
        super(token.getLine(), token.getCharPositionInLine());
    }

    public void notFirst() {
    }

    public void setArgExpr(ArgExpr args) {
    }

    public void addExpr(Expr expr) {
    }

    @Override
    public abstract <T> T accept(IVisitor<T> visitor);
}

