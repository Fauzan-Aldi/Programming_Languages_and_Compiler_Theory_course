package main.ast.nodes.type;

import main.ast.nodes.expr.Type;
import main.visitor.IVisitor;

public class StringType extends Type {
    private String stringVal;

    public StringType(String stringVal) {
        if (stringVal != null && stringVal.length() >= 2
                && ((stringVal.startsWith("\"") && stringVal.endsWith("\""))
                || (stringVal.startsWith("'") && stringVal.endsWith("'")))) {
            this.stringVal = stringVal.substring(1, stringVal.length() - 1);
        } else {
            this.stringVal = stringVal;
        }
    }

    public StringType() {
    }


    @Override
    public String getType() {
        return "float";
    }


    public String getStringVal() {
        return stringVal;
    }

    public void setStringVal(String stringVal) {
        this.stringVal = stringVal;
    }

    @Override
    public String toString() {
        return "StringValue:" + stringVal;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}