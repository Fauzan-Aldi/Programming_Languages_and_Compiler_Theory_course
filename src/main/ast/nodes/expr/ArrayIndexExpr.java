
package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class ArrayIndexExpr extends Expr {
    private final Expr array;
    private final Expr index;

    public ArrayIndexExpr(Expr array, Expr index) {
        this.array = array;
        this.index = index;
    }

    public Expr getArray() {
        return array;
    }

    public Expr getIndex() {
        return index;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return array+ "";
    }
}
