package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;

import java.util.Objects;

public class DeclarationSpecifier extends Node {

    private String rawType;

    private TypeSpecifier typeSpecifier;

    public DeclarationSpecifier() {

        super(-1, -1);

    }

    public DeclarationSpecifier(int line, int column) {
        super(line, column);
    }

    public DeclarationSpecifier(Token tok) {
        super(tok.getLine(), tok.getCharPositionInLine());
        this.rawType = tok.getText();

    }

    public void setRawType(String rawType) {
        this.rawType = rawType;
    }

    public String getRawType() {
        return rawType;
    }

    public void setTypeSpecifier(TypeSpecifier ts) {
        this.typeSpecifier = ts;
    }

    public TypeSpecifier getTypeSpecifier() {
        return typeSpecifier;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        if (rawType != null && !rawType.isEmpty())
            return typeSpecifier == null ? rawType : rawType + " " + typeSpecifier;
        return typeSpecifier != null ? typeSpecifier.toString() : "<>";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DeclarationSpecifier)) return false;
        DeclarationSpecifier that = (DeclarationSpecifier) o;
        return Objects.equals(rawType, that.rawType) &&
                Objects.equals(typeSpecifier, that.typeSpecifier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rawType, typeSpecifier);
    }
}
