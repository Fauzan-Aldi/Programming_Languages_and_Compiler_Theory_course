package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;
import java.util.Objects;

public class Initializer extends Node {
    private Expr expr;
    private InitializerList initList;

    public Initializer() { }

    public Initializer(Expr expr, Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.expr = Objects.requireNonNull(expr);
    }

    public Initializer(InitializerList list, Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.initList = Objects.requireNonNull(list);
    }

    public Expr getExpr() {
        return expr;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public InitializerList getInitializerList() {
        return initList;
    }

    public void setInitializerList(InitializerList list) {
        this.initList = list;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        if (expr != null) {
            return expr.toString();
        } else if (initList != null) {
            return initList.toString();
        }
        return "";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Initializer)) return false;
        Initializer that = (Initializer) o;
        return getLine() == that.getLine()
                && getColumn() == that.getColumn()
                && Objects.equals(expr, that.expr)
                && Objects.equals(initList, that.initList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getLine(), getColumn(), expr, initList);
    }
}