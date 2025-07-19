package main.ast.nodes.declaration;

import java.util.ArrayList;
import java.util.List;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;


public class InitializerList {
    private final List<Designation> designations = new ArrayList<>();
    private final List<Initializer> initializers = new ArrayList<>();

    public void addDesignation(Designation d){ designations.add(d); }
    public void addInitializer(Initializer i){ initializers.add(i); }
    public List<Initializer> getInitializers(){ return initializers; }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}