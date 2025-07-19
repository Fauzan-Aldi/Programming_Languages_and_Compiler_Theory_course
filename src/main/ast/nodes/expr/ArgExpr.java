package main.ast.nodes.expr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import main.visitor.IVisitor;

public class ArgExpr extends Expr {
    private final List<Expr> args = new ArrayList<>();

    public ArgExpr(Expr first) {
        args.add(first);
    }

    public void notFirstExpr() {
    }

    public void addExpr(Expr e) {
        args.add(e);
    }

    public List<Expr> getArgs() {
        return Collections.unmodifiableList(args);
    }

    public void setArgs(List<Expr> args) {
        this.args.clear();
        this.args.addAll(args);
    }

    @Override
    public <T> T accept(IVisitor<T> v) {
        return v.visit(this);
    }

    @Override
    public String toString() {
        return args.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "));
    }
}
