package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.ast.nodes.expr.Expr;
import java.util.List;

public class Pointer {
    private int level = 0;
    private boolean hasConst = false;
    public void addPointer(boolean isConst){ level++; hasConst |= isConst; }
    public int  getLevel(){ return level; }
    public boolean isConst(){ return hasConst; }
}