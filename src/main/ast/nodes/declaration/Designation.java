package main.ast.nodes.declaration;

import java.util.ArrayList;
import java.util.List;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class Designation {
    private final List<Designator> designators = new ArrayList<>();
    public void addDesignator(Designator d){ designators.add(d); }
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}