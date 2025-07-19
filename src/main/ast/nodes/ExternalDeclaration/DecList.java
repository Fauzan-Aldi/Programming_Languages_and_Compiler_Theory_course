package main.ast.nodes.ExternalDeclaration;

import java.util.ArrayList;
import java.util.List;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.Declaration;

import main.visitor.IVisitor;

public class DecList extends Node {
    private final List<Declaration> declarations = new ArrayList<>();
    private int line;
    public int getLine() {
        return line;
    }
    public void setLine(int line) {
        this.line = line;
    }

    public void addDeclaration(Declaration d) {
        declarations.add(d);
    }

    public List<Declaration> getDeclarations() {
        return declarations;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
