package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import main.ast.nodes.expr.Identifier;
import main.visitor.IVisitor;

import java.util.Objects;
import java.util.stream.Collectors;

public class DirectDec extends Node {
    private Identifier   identifier;
    private Declarator   nested;
    private DirectDec    inner;
    private Expr         expr;
    private ParameterList params;
    private IdentifierList idList;

    public DirectDec() {
    }

    public DirectDec(Identifier id) {
        super(id.getLine(), id.getColumn());
        this.identifier = id;
    }

    /**
     * Sets the identifier token for this DirectDec.
     */
    public void setIdentifier(Identifier id) {
        this.identifier = id;
    }

    /**
     * Alias for setIdentifier to match naming conventions in ParameterDec.
     */
    public void setIdentifierToken(Identifier id) {
        setIdentifier(id);
    }

    /**
     * Returns the identifier token for this DirectDec.
     */
    public Identifier getIdentifierToken() {
//        if (identifier == null) return null;
        if (this.inner == null) {
            return this.identifier;
        }
        return this.inner.getIdentifierToken();
    }

    public void setDeclarator(Declarator nested) {
        this.nested = nested;
    }

    public Declarator getNestedDeclarator() {
        return nested;
    }

    public void setDirectDec(DirectDec inner) {
        this.inner = inner;
    }

    public DirectDec getInner() {
        return inner;
    }

    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Expr getExpr() {
        return expr;
    }

    public ParameterList getParameterList() {
        return params;
    }

    public void setParameterList(ParameterList parameterList) {
        this.params = parameterList;
    }

    public void setIdentifierList(IdentifierList list) {
        this.idList = list;
    }

    public IdentifierList getIdentifierList() {
        return idList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (identifier != null) {
            sb.append(identifier.getName());
        } else if (nested != null) {
            sb.append("(").append(nested).append(")");
        }
        if (inner != null) {
            sb.append(inner.toString());
        }
        if (expr != null) {
            // array sizes omitted in toString
        }
        if (params != null) {
            sb.append("(")
                    .append(params.getParameters().stream()
                            .map(Object::toString)
                            .collect(Collectors.joining(", ")))
                    .append(")");
        }
        if (idList != null) {
            sb.append("(")
                    .append(String.join(", ", idList.getIdentifiers()))
                    .append(")");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DirectDec)) return false;
        DirectDec that = (DirectDec) o;
        return Objects.equals(identifier, that.identifier)
                && Objects.equals(nested, that.nested)
                && Objects.equals(inner, that.inner)
                && Objects.equals(expr, that.expr)
                && Objects.equals(params, that.params)
                && Objects.equals(idList, that.idList)
                && getLine() == that.getLine()
                && getColumn() == that.getColumn();
    }

    @Override
    public int hashCode() {
        return Objects.hash(identifier, nested, inner, expr, params, idList, getLine(), getColumn());
    }
}