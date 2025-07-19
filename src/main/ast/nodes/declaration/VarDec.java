package main.ast.nodes.declaration;

import main.ast.nodes.Stmt.Stmt;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class VarDec extends Stmt {
    private String type;
    private final String name;
    private Expr   init;

    public VarDec(String name) {
        this(null, name, null);
    }

    public VarDec(String type, String name, Expr init) {
        this.type = type;
        this.name = name;
        this.init = init;
    }

    public String getType() {
        return type;
    }
    public void setTypeName(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Expr getInit() {
        return init;
    }
    public void setInit(Expr init) {
        this.init = init;
    }


    public Expr getRight() {
        return init;
    }

    @Override
    public String toString() {
        return init != null ? init.toString() : name;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
