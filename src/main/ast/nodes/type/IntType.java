package main.ast.nodes.type;

import main.visitor.IVisitor;

public class IntType extends Type {
    private int intVal;

    public IntType(int intVal) {
        this.intVal = intVal;
    }

    public IntType() {
    }

    public int getIntVal() {
        return intVal;
    }

    public void setIntVal(int intVal) {
        this.intVal = intVal;
    }

    @Override
    public String toString() {
        return "IntValue:" + String.valueOf(this.intVal);
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public String getType() {
        return "int";
    }

    @Override
    public boolean isNumericType() {
        return true;
    }

}