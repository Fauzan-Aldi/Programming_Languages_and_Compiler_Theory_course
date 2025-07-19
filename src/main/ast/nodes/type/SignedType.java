package main.ast.nodes.type;

import main.visitor.IVisitor;

public class SignedType extends Type {
    private String signedVal;

    public SignedType(String signedVal) {
        this.signedVal = signedVal;
    }

    public SignedType() {
    }

    public String getSignedVal() {
        return signedVal;
    }

    public void setSignedVal(String signedVal) {
        this.signedVal = signedVal;
    }

//    @Override
    public String getType() {
        return "signed";
    }

    @Override
    public String toString() {
        return "SignedValue: " + String.valueOf(this.signedVal);
    }

//    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this); // Visitor pattern handling
    }
}
