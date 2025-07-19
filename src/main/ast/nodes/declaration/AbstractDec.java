package main.ast.nodes.declaration;



import main.ast.nodes.Node;
import main.visitor.IVisitor;
import java.util.Objects;

public class AbstractDec extends Node {
    private Pointer pointer;
    private DirectAbsDec directAbsDec;

    public AbstractDec() {
        super();
    }

    public AbstractDec(Pointer pointer, DirectAbsDec directAbsDec) {
        super();
        this.pointer = Objects.requireNonNull(pointer);
        this.directAbsDec = Objects.requireNonNull(directAbsDec);
    }

    public Pointer getPointer() {
        return pointer;
    }

    public void setPointer(Pointer pointer) {
        this.pointer = pointer;
    }

    public DirectAbsDec getDirectAbsDec() {
        return directAbsDec;
    }

    public void setDirectAbsDec(DirectAbsDec directAbsDec) {
        this.directAbsDec = directAbsDec;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (pointer != null) {
            sb.append(pointer.toString());
        }
        if (directAbsDec != null) {
            sb.append(directAbsDec.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AbstractDec)) return false;
        AbstractDec that = (AbstractDec) o;
        return Objects.equals(pointer, that.pointer) &&
                Objects.equals(directAbsDec, that.directAbsDec) &&
                getLine() == that.getLine() &&
                getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(pointer, directAbsDec, getLine(), getColumn());
    }
}