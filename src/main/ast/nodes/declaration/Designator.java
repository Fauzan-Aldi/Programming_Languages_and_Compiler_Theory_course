package main.ast.nodes.declaration;

import java.util.ArrayList;
import java.util.List;
import main.ast.nodes.expr.Expr;


public class Designator {
    private Expr expr;
    private int line;

    public void setExpr(Expr e){ this.expr = e; }
    public void setLine(int l){ this.line = l; }
}