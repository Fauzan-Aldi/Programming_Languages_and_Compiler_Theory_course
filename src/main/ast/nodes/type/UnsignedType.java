package main.ast.nodes.type;

public class UnsignedType extends Type {
    private String unsignedVal;

    public UnsignedType(String unsignedVal) {
        this.unsignedVal = unsignedVal;
    }

    public UnsignedType() {

    }

    public String getType() {
        return "unsigned";
    }

    public String getUnsignedVal() {
        return unsignedVal;
    }

    public void setUnsignedVal(String unsignedVal) {
        this.unsignedVal = unsignedVal;
    }

    @Override
    public String toString() {
        return "UnsignedValue: " + String.valueOf(this.unsignedVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }
}
