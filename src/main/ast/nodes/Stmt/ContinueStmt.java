package main.ast.nodes.Stmt;

import main.visitor.IVisitor;

public class ContinueStmt extends Stmt {
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
