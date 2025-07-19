package main.ast.nodes.Stmt;

import main.ast.nodes.For.ForCondition;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;
import java.util.Objects;

public class IterStmt extends Stmt {
    private Expr         expr;
    private Stmt         stmt;
    private ForCondition forCondition;
    private String       type;
    private int          line;

    public IterStmt() {

    }

    public IterStmt(String type, Expr expr, Stmt stmt, int line) {
        this.type  = type;
        this.expr  = expr;
        this.stmt  = stmt;
        this.line  = line;
    }

    public IterStmt(String type, ForCondition forCondition, Stmt stmt, int line) {
        this.type         = type;
        this.forCondition = forCondition;
        this.stmt         = stmt;
        this.line         = line;
    }

    public void setExpr(Expr e) { this.expr = e;
    }
    public void setStmt(Stmt s) { this.stmt = s; }
    public void setForCondition(ForCondition f) { this.forCondition = f; }
    public void setType(String t) { this.type = t; }
    public void setLine(int l) { this.line = l; }

    public Expr getExpr() { return expr; }
    public Stmt getStmt() { return stmt; }
    public ForCondition getForCondition() { return forCondition; }
    public String getType() { return type; }
    public int getLine() { return line; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IterStmt)) return false;
        IterStmt that = (IterStmt) o;
        return line == that.line
                && Objects.equals(type, that.type)
                && Objects.equals(expr, that.expr)
                && Objects.equals(stmt, that.stmt)
                && Objects.equals(forCondition, that.forCondition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, line, expr, stmt, forCondition);
    }

    @Override
    public String toString() {
        switch (type) {
            case "while":
                return "while (" + expr + ") " + stmt;
            case "do":
                return "do " + stmt + " while (" + expr + ");";
            case "for":
                return "for (" + forCondition + ") " + stmt;
            default:
                return "<unknown-loop>";
        }
    }
}
