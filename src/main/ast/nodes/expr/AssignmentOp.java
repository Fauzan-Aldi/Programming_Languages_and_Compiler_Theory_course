package main.ast.nodes.expr;

import main.visitor.IVisitor;

public class AssignmentOp extends Expr {
    private final String op;
    private int line;

    public AssignmentOp(String op) {
        this.op = op; }
    public String getOp()            { return op; }
    public int getLine()             { return line; }
    public void setLine(int line)    { this.line = line; }
    @Override
    public String toString() {
        return op;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
