package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class Constant extends Expr {
    private String value;

    public Constant(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {this.value= value;}

    public String toString() {
        return value;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
