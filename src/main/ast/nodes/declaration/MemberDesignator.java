package main.ast.nodes.declaration;

import main.ast.nodes.declaration.designator.Designator;
import main.visitor.IVisitor;

public class MemberDesignator extends Designator {
    private final String memberName;

    public MemberDesignator(String name) { this.memberName = name; }

    public String getMemberName() { return memberName; }

    @Override public <T> T accept(IVisitor<T> v) { return v.visit(this); }
}
