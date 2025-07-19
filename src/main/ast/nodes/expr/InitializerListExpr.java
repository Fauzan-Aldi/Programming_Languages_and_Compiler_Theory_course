package main.ast.nodes.expr;

import main.visitor.IVisitor;
import java.util.List;

public class InitializerListExpr extends Expr {
    private final List<Type> values;

    public InitializerListExpr(List<Type> values) {
        this.values = values;
    }

    public List<Type> getValues() {
        return values;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "{" + String.join(", ",
                values.stream().map(Object::toString).toArray(String[]::new))
                + "}";
    }
}
