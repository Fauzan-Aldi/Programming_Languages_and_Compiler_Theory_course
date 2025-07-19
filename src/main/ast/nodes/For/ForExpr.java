package main.ast.nodes.For;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class ForExpr extends Node {

    private final List<Expr> expressions = new ArrayList<>();

    public ForExpr(Expr first) { expressions.add(first); }

    public void addExpr(Expr e) { expressions.add(e); }

    public List<Expr> getExpressions() {
        return Collections.unmodifiableList(expressions);
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
    @Override
    public String toString() {
        if (expressions.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Expr e : expressions) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(e.toString());
        }
        return sb.toString();
    }

}
