package main.ast.nodes.type;

public class FloatType extends Type {
    private float floatVal;

    public FloatType(float floatVal) {
        this.floatVal = floatVal;
    }

    public FloatType() {
    }

    public float getFloatVal() {
        return floatVal;
    }

    public void setFloatVal(float floatVal) {
        this.floatVal = floatVal;
    }

    public String getType() {
        return "float";
    }

    @Override
    public String toString() {
        return "FloatValue: " + String.valueOf(this.floatVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }
}
