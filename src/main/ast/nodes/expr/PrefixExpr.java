package main.ast.nodes.expr;

import java.util.ArrayList;
import java.util.List;

import main.ast.nodes.declaration.TypeName;
import main.visitor.IVisitor;
public class PrefixExpr extends Expr {
    private final List<String> ops = new ArrayList<>();
    private Expr operand;
    private TIExpr tiExpr;
    private UnaryOperator unaryOp;
    private CastExpr castExpr;
    private TypeName typeName;
    private String identifier, constant;
    public PrefixExpr() { }

    public void addOp(String op)           { ops.add(op); }
    public void setIdentifier(String id)   { this.identifier = id; }
    public void setConstant(String c)      { this.constant = c; }
    public void setExpr(Expr e)            { this.operand = e;  }
    public void setTIExpr(TIExpr tie)      { this.tiExpr = tie; }
    public void setUnaryOp(UnaryOperator u){ this.unaryOp = u; }
    public void setCastExpr(CastExpr c)    { this.castExpr = c; }
    public void setTypeName(TypeName tn)   { this.typeName = tn; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String op : ops) {
            sb.append(op);
        }
        if (operand != null) {
            sb.append(operand);
        } else if (identifier != null) {
            sb.append(identifier);
        } else if (constant != null) {
            sb.append(constant);
        } else if (tiExpr != null) {
            sb.append(tiExpr);
        } else if (castExpr != null) {
            sb.append(castExpr);
        } else if (typeName != null) {
            sb.append("sizeof(").append(typeName).append(")");
        }
        return sb.toString();
    }


    @Override public <T> T accept(IVisitor<T> v) { return v.visit(this); }
}


