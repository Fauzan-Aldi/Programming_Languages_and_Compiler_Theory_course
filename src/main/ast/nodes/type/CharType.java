package main.ast.nodes.type;

public class CharType extends Type {
    private char charVal;

    public CharType(char charVal) {
        this.charVal = charVal;
    }

    public CharType() {

    }

    public char getCharVal() {
        return charVal;
    }

    public void setCharVal(char charVal) {
        this.charVal = charVal;
    }

    public String getType() {
        return "char";
    }

    @Override
    public String toString() {
        return "CharValue: " + String.valueOf(this.charVal);
    }

//    @Override
//    public <T> T accept(IVisitor<T> visitor) {
//        return visitor.visit(this); // Visitor pattern handling
//    }
}
