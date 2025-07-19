package main.ast.nodes.ExternalDeclaration;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.Declaration;
import main.ast.nodes.ExternalDeclaration.FunctionDefinition;
import main.visitor.IVisitor;

public class ExternalDeclaration extends Node {
    private FunctionDefinition functionDefinition;
    private Declaration        declaration;
    private int                line;

    public ExternalDeclaration() {
    }

    public FunctionDefinition getFunctionDefinition() {
        return functionDefinition;
    }

    public void setFunctionDefinition(FunctionDefinition functionDefinition) {
        this.functionDefinition = functionDefinition;
    }

    public Declaration getDeclaration() {
        return declaration;
    }

    public void setDeclaration(Declaration declaration) {
        this.declaration = declaration;
    }

    public int getLine() {
        return line;
    }
    @Override
    public String toString() {
        if (functionDefinition != null) {
            return functionDefinition.toString();
        }
        if (declaration != null) {
            return declaration.toString();
        }
        return "<empty external declaration at line " + line + ">";
    }

    public void setLine(int line) {
        this.line = line;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
