package main.ast.nodes.Stmt;

import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class Assign extends Stmt {
    private String leftHand;
    private Expr rightHand;
    private String operator;
    private int indentLevel;

    public Assign(String operator, String leftHand, Expr rightHand, int indentLevel) {
        this.operator = operator;
        this.leftHand = leftHand;
        this.rightHand = rightHand;
        this.indentLevel = indentLevel;
    }
    public Assign(String leftHand, Expr rightHand) {
        this("=", leftHand, rightHand, 0);
    }

    public String getLeftHand() {
        return leftHand;
    }

    public void setLeftHand(String leftHand) {
        this.leftHand = leftHand;
    }

    public Expr getRightHand() {
        return rightHand;
    }

    public void setRightHand(Expr rightHand) {
        this.rightHand = rightHand;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public int getIndentLevel() {
        return indentLevel;
    }

    public void setIndentLevel(int indentLevel) {
        this.indentLevel = indentLevel;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);  // Visit this assignment node
    }

    @Override
    public String toString() {
        return leftHand + " " + operator + " " + rightHand.toString();  // Return a simple string representation
    }
}
