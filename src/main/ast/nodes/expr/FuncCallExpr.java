package main.ast.nodes.expr;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a function call expression, e.g. foo(a, b, c)
 */
public class FuncCallExpr extends Expr {
    private String name;
    private final List<Expr> args;

    /**
     * Construct a call with a name and an explicit args list.
     */
    public FuncCallExpr(String name, List<Expr> args) {
        this.name = name;
        this.args = (args != null) ? args : new ArrayList<>();
    }

    /**
     * Construct a call with no arguments.
     */
    public FuncCallExpr(String name) {
        this(name, new ArrayList<>());
    }

    /** Add a single argument to this call. */
    public void addArg(Expr e) {
        this.args.add(e);
    }

    /** Get the list of argument expressions. */
    public List<Expr> getArgs() {
        return args;
    }

    /** Get the called function's name. */
    public String getName() {
        return name;
    }

    /** Change the called function's name. */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        String joined = args.stream()
                .map(Expr::toString)
                .collect(Collectors.joining(", "));
        return name + "(" + joined + ")";
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}