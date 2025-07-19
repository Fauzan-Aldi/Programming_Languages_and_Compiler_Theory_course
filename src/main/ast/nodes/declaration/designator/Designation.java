package main.ast.nodes.declaration.designator;

import java.util.List;
import main.visitor.IVisitor;

public class Designation extends Designator {
    private final List<Designator> designators;
    private final String assignToken;

    public Designation(List<Designator> designators, String assignTok) {
        this.designators = designators;
        this.assignToken = assignTok;
    }

    public List<Designator> getDesignators() { return designators; }

    @Override public <T> T accept(IVisitor<T> v) { return v.visit(this); }
}
