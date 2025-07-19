package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;
import java.util.Objects;

public class TypeSpecifier extends Node {
    private String name;

    public TypeSpecifier(String name, int line, int column) {
        super(line, column);
        this.name = Objects.requireNonNull(name);
    }

    public TypeSpecifier(Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.name = token.getText();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TypeSpecifier)) return false;
        TypeSpecifier that = (TypeSpecifier) o;
        return name.equals(that.name)
                && getLine() == that.getLine()
                && getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, getLine(), getColumn());
    }
}
