package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;
import java.util.Objects;

public class SpecifierQualifierList extends Node {
    private TypeSpecifier typeSpecifier;
    private SpecifierQualifierList next;

    public SpecifierQualifierList(TypeSpecifier typeSpecifier) {
        super(typeSpecifier.getLine(), typeSpecifier.getColumn());
        this.typeSpecifier = typeSpecifier;
    }

    public void setSpecifierQualifierList(SpecifierQualifierList next) {
        this.next = next;
    }

    public TypeSpecifier getTypeSpecifier() {
        return typeSpecifier;
    }

    public SpecifierQualifierList getNext() {
        return next;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        typeSpecifier.accept(visitor);
        if (next != null) next.accept(visitor);
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(typeSpecifier.toString());
        if (next != null) {
            sb.append(" ").append(next.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SpecifierQualifierList)) return false;
        SpecifierQualifierList that = (SpecifierQualifierList) o;
        return Objects.equals(typeSpecifier, that.typeSpecifier)
                && Objects.equals(next, that.next)
                && getLine() == that.getLine()
                && getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeSpecifier, next, getLine(), getColumn());
    }
}