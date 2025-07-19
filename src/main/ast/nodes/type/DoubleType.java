package main.ast.nodes.type;

public class DoubleType extends Type {
    private double doubleVal;

    public DoubleType(double doubleVal) {
        this.doubleVal = doubleVal;
    }

    public double getDoubleVal() {
        return doubleVal;
    }

    public DoubleType(String text) {
        this(Double.parseDouble(text));
    }

    public DoubleType() {
    }

    public String getType() {
        return "double";
    }

    public void setDoubleVal(double doubleVal) {
        this.doubleVal = doubleVal;
    }

    @Override
    public String toString() {
        return "DoubleValue: " + String.valueOf(this.doubleVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }
}
