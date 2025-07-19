package main.ast.nodes.type;

public class LongType extends Type {
    private String longVal;

    public LongType(String longVal) {
        this.longVal = longVal;
    }

    public LongType() {
    }

    public String getLongVal() {
        return longVal;
    }

//    @Override
    public String getType() {
        return "long";
    }

    public void setLongVal(String longVal) {
        this.longVal = longVal;
    }

    @Override
    public String toString() {
        return "LongValue: " + String.valueOf(this.longVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this);
//    }
}
