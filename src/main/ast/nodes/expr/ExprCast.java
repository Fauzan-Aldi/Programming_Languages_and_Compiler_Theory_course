package main.ast.nodes.expr;

import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

public class ExprCast extends Expr {
    private final TypeName typeName;
    private final CastExpr castExpr;

    public ExprCast(TypeName typeName, CastExpr castExpr) {
        this.typeName = typeName;
        this.castExpr = castExpr;
    }

    public TypeName getTypeName() { return typeName; }
    public CastExpr getCastExpr() { return castExpr; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}