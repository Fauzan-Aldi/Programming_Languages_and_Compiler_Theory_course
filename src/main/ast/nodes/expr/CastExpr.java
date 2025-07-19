package main.ast.nodes.expr;

import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;

public class CastExpr extends Expr {
    private TypeName typeName;
    private CastExpr nested;
    private Expr expr;
    private String number;

    public void setTypeName(TypeName t) { this.typeName = t; }
    public void setCastExpr(CastExpr c) { this.nested = c; }
    public void setExpr(Expr e) { this.expr = e; }
    public void setNum(String n) { this.number = n; }

    public TypeName getTypeName() { return typeName; }
    public CastExpr getNested() { return nested; }
    public Expr getExpr() { return expr; }
    public String getNumber() { return number; }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}