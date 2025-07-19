// src/main/java/main/ast/nodes/expr/TIExpr.java
package main.ast.nodes.expr;

import main.ast.nodes.declaration.TypeName;
import main.ast.nodes.declaration.InitializerList;
import main.visitor.IVisitor;

public class TIExpr extends Expr {
    private final TypeName typeName;
    private final InitializerList initList;

    public TIExpr(TypeName typeName, InitializerList initList) {
        this.typeName = typeName;
        this.initList = initList;
    }

    public TypeName getTypeName() {
        return typeName;
    }

    public InitializerList getInitList() {
        return initList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}