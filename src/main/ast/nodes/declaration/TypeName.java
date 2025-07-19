package main.ast.nodes.declaration;

import main.ast.nodes.Stmt.Stmt;
import main.visitor.IVisitor;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.*;
import main.visitor.IVisitor;
import java.util.Objects;

public class TypeName extends Node {
    private SpecifierQualifierList specList;
    private AbstractDec abstractDec;

    public TypeName(SpecifierQualifierList specList) {
        super(specList.getLine(), specList.getColumn());
        this.specList = specList;
    }

    public TypeName(SpecifierQualifierList specList, AbstractDec abstractDec) {
        super(specList.getLine(), specList.getColumn());
        this.specList = specList;
        this.abstractDec = abstractDec;
    }

    public SpecifierQualifierList getSpecifierList() {
        return specList;
    }

    public void setSpecifierList(SpecifierQualifierList specList) {
        this.specList = specList;
    }

    public AbstractDec getAbstractDec() {
        return abstractDec;
    }

    public void setAbstractDec(AbstractDec abstractDec) {
        this.abstractDec = abstractDec;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(specList.toString());
        if (abstractDec != null) {
            sb.append(" ").append(abstractDec.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TypeName)) return false;
        TypeName that = (TypeName) o;
        return Objects.equals(specList, that.specList)
                && Objects.equals(abstractDec, that.abstractDec)
                && getLine() == that.getLine()
                && getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(specList, abstractDec, getLine(), getColumn());
    }
}
