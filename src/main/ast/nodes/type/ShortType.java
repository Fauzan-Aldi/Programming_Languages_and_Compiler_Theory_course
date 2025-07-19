package main.ast.nodes.type;

public class ShortType extends Type {
    private short shortVal;

    public ShortType(short shortVal) {
        this.shortVal = shortVal;
    }

    public ShortType() {
    }

    public short getShortVal() {
        return shortVal;
    }

    public void setShortVal(short shortVal) {
        this.shortVal = shortVal;
    }

//    @Override
    public String getType() {
        return "short";
    }

    @Override
    public String toString() {
        return "ShortValue: " + String.valueOf(this.shortVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }

}
