package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Identifier;
import main.ast.nodes.declaration.DirectDec;
import main.ast.nodes.declaration.Pointer;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;
import java.util.Objects;

public class Declarator extends Node {
    private Pointer   pointer;
    private DirectDec directDec;

    public Declarator() { }

    public Declarator(Pointer pointer, DirectDec directDec, Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.pointer   = pointer;
        this.directDec = directDec;
    }

    public Pointer getPointer() {
        return pointer;
    }

    public void setPointer(Pointer pointer) {
        this.pointer = pointer;
    }

    public DirectDec getDirectDec() {
        return directDec;
    }

    public void setDirectDec(DirectDec directDec) {
        this.directDec = directDec;
    }

    public Identifier getIdentifierToken() {
        return directDec.getIdentifierToken();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (pointer != null) {
            sb.append(pointer.toString()).append(" ");
        }
        sb.append(directDec.toString());
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Declarator)) return false;
        Declarator that = (Declarator) o;
        return Objects.equals(pointer, that.pointer)
                && Objects.equals(directDec, that.directDec)
                && getLine() == that.getLine()
                && getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(pointer, directDec, getLine(), getColumn());
    }
}