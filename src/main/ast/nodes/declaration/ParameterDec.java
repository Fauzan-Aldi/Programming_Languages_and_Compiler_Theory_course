package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Identifier;
import main.visitor.IVisitor;

import java.util.Objects;

public class ParameterDec extends Node {
    private DeclarationSpecifiers specs;
    private Declarator declarator;
    private AbstractDec abstractDec;
    private Identifier identifierToken;

    public ParameterDec(DeclarationSpecifiers specs) {
        super(specs.getLine(), 0);
        this.specs = Objects.requireNonNull(specs);
    }

    public DeclarationSpecifiers getSpecs() {
        return specs;
    }

    public void setSpecs(DeclarationSpecifiers specs) {
        this.specs = specs;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
        this.identifierToken = extractIdentifier(declarator);
    }

    public AbstractDec getAbstractDec() {
        return abstractDec;
    }

    public void setAbstractDec(AbstractDec abstractDec) {
        this.abstractDec = abstractDec;
    }

    public Identifier getIdentifierToken() {
        if (identifierToken == null) {
            identifierToken = extractIdentifier(declarator);
        }
        return identifierToken;
    }

    public void setIdentifierToken(Identifier id) {
        this.identifierToken = id;
    }

    private Identifier extractIdentifier(Declarator declarator) {
        if (declarator == null) {
            return null;
        }
        return declarator.getIdentifierToken();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(specs.toString());
        if (declarator != null) {
            sb.append(" ").append(declarator.toString());
        } else if (abstractDec != null) {
            sb.append(" ").append(abstractDec.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ParameterDec))
            return false;
        ParameterDec that = (ParameterDec) o;
        return Objects.equals(specs, that.specs)
                && Objects.equals(declarator, that.declarator)
                && Objects.equals(abstractDec, that.abstractDec)
                && Objects.equals(getIdentifierToken(), that.getIdentifierToken());
    }

    @Override
    public int hashCode() {
        return Objects.hash(specs, declarator, abstractDec, getIdentifierToken());
    }
}
