package main.ast.nodes.type;

import main.ast.nodes.expr.Type;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IdentifierType extends Type {
    private String name;

    private List<Type> typeParameters = Collections.emptyList();

    public IdentifierType(String name) {
        this.name = name;
    }

    public IdentifierType() {
        this.name = null;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTypeParameters(List<Type> typeParameters) {
        this.typeParameters = typeParameters == null
                ? Collections.emptyList()
                : new ArrayList<>(typeParameters);
    }

    public String getName() {
        return name;
    }

    public List<Type> getTypeParameters() {
        return typeParameters;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getType() {
        return name;
    }

    @Override
    public String toString() {
        if (typeParameters.isEmpty()) {
            return name;
        } else {
            String params = String.join(", ",
                    typeParameters.stream().map(Object::toString).toArray(String[]::new));
            return name + "<" + params + ">";
        }
    }
}
