package main.ast.nodes.expr;

import main.visitor.IVisitor;
import java.util.List;
public class ArgumentListExpr extends Expr {
    private final List<Expr> arguments;

    public ArgumentListExpr(List<Expr> arguments) {
        this.arguments = arguments;
    }

    public List<Expr> getArguments() {
        return arguments;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Arguments" + arguments;
    }
}
