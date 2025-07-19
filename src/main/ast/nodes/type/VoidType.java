package main.ast.nodes.type;

public class VoidType extends Type {
    @Override
    public String toString() {
        return "VoidValue";
    }

    public String getType() {
        return "void";
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }
}
