package main.ast.nodes.Stmt;

import main.visitor.IVisitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class BlockStmt extends Stmt {
    private List<Stmt> statements;

    public BlockStmt() {
        this.statements = new ArrayList<>();
    }

    public BlockStmt(List<Stmt> statements) {
        this.statements = new ArrayList<>(statements);
    }

    public List<Stmt> getStatements() {
        return statements;
    }

    public void setStatements(List<Stmt> statements) {
        this.statements = statements != null
                ? new ArrayList<>(statements)
                : new ArrayList<>();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BlockStmt)) return false;
        BlockStmt that = (BlockStmt) o;
        return Objects.equals(statements, that.statements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(statements);
    }

    @Override
    public String toString() {
        return statements.stream()
                .map(Object::toString)
                .collect(Collectors.joining("\n"));
    }
}
