package main.ast.nodes.declaration;

import main.visitor.IVisitor;

public class TypedefSpecifier extends DeclarationSpecifier {
    private String aliasName;

    public TypedefSpecifier(String aliasName) {
        this.aliasName = aliasName;
    }

    public TypedefSpecifier() { }

    public String getAliasName() {
        return aliasName;
    }

    public void setAliasName(String aliasName) {
        this.aliasName = aliasName;
    }

    @Override
    public String toString() {
        return this.aliasName;
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
