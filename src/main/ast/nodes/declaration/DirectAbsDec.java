package main.ast.nodes.declaration;

import main.ast.nodes.expr.Expr;



public class DirectAbsDec {
    private DirectAbsDec inner;
    private Expr         expr;
    private ParameterList params;
    private AbstractDec  nested;

    public void setDirectAbsDec(DirectAbsDec d){ inner = d; }
    public void setExpr(Expr e){ expr = e; }
    public void setParameterList(ParameterList p){ params = p; }
    public void setAbstractDec(AbstractDec a){ nested = a; }
}