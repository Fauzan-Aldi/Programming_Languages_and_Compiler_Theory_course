package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Identifier;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;

import java.util.Objects;

public class InitDeclarator extends Node {
    private final Declarator declarator;
    private Initializer initializer;

    public InitDeclarator(Declarator declarator) {
        this.declarator = Objects.requireNonNull(declarator);
    }

    public InitDeclarator(Declarator declarator, Initializer initializer, Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.declarator = Objects.requireNonNull(declarator);
        this.initializer = initializer;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    public Identifier getIdentifierToken() {
        return declarator.getDirectDec().getIdentifierToken();
    }

    public Initializer getInitializer() {
        return initializer;
    }

    public void setInitializer(Initializer initializer) {
        this.initializer = initializer;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        if (initializer != null) {
            return declarator.toString() + " = " + initializer.toString();
        }
        return declarator.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof InitDeclarator)) return false;
        InitDeclarator that = (InitDeclarator) o;
        return Objects.equals(getLine(), that.getLine())
                && Objects.equals(getColumn(), that.getColumn())
                && Objects.equals(declarator, that.declarator)
                && Objects.equals(initializer, that.initializer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getLine(), getColumn(), declarator, initializer);
    }
}