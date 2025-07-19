package main.ast.nodes.expr;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import main.visitor.IVisitor;

public class CommaExpr extends Expr {
    private final List<Expr> exprs = new ArrayList<>();

    public CommaExpr(Expr first) {
        exprs.add(first);
    }

    public void addExpr(Expr e) {
        exprs.add(e);
    }

    public List<Expr> getExprs() {
        return exprs;
    }

    @Override
    public String toString() {
        return exprs.stream()
                .map(Expr::toString)
                .collect(Collectors.joining(", "));
    }

    @Override
    public <T> T accept(IVisitor<T> v) {
        return v.visit(this);
    }
}