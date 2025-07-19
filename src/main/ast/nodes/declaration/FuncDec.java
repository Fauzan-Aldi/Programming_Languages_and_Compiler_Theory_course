package main.ast.nodes.declaration;

import java.util.ArrayList;
import java.util.List;
import main.ast.nodes.Node;
import main.ast.nodes.Stmt.BlockStmt;
import main.ast.nodes.Stmt.CompoundStmt;
import main.ast.nodes.declaration.DeclarationSpecifier;
import main.ast.nodes.expr.Identifier;
import main.visitor.IVisitor;


public class FuncDec extends Node {
    private List<DeclarationSpecifier> declSpecifiers;
    private Identifier functionName;
    private CompoundStmt body;
    private int line;

    public FuncDec() {
        this.declSpecifiers = new ArrayList<>();
    }

    public List<DeclarationSpecifier> getDeclSpecifiers() {
        return declSpecifiers;
    }


    public void setDeclSpecifiers(DeclarationSpecifiers specs) {
        this.declSpecifiers = specs.getSpecifiers();
    }

    public Identifier getFunctionName() {
        return functionName;
    }

    public void setFunctionName(Identifier functionName) {
        this.functionName = functionName;
    }

    public CompoundStmt getBody() {
        return body;
    }

    public void setBody(CompoundStmt body) {
        this.body = body;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }
    @Override
    public String toString() {
        return functionName.toString();
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}