package main.ast.nodes.ExternalDeclaration;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.DeclarationSpecifiers;
import main.ast.nodes.declaration.Declarator;
import main.ast.nodes.Stmt.CompoundStmt;
import main.visitor.IVisitor;
import java.util.Objects;


public class FunctionDefinition extends Node {
    private DeclarationSpecifiers decSpecifiers;
    private Declarator            declarator;
    private DecList               decList;
    private CompoundStmt          compoundStmt;
    private int                   line;

    public FunctionDefinition() {

    }

    public FunctionDefinition(DeclarationSpecifiers decSpecifiers,
                              Declarator declarator,
                              DecList decList,
                              CompoundStmt compoundStmt,
                              int line) {
        this.decSpecifiers = decSpecifiers;
        this.declarator    = declarator;
        this.decList       = decList;
        this.compoundStmt  = compoundStmt;
        this.line          = line;


    }

    public DeclarationSpecifiers getDecSpecifiers() {
        return decSpecifiers;
    }
    public void setDecSpecifiers(DeclarationSpecifiers decSpecifiers) {
        this.decSpecifiers = decSpecifiers;
    }

    public Declarator getDeclarator() {

        return declarator;
    }
    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    public DecList getDecList() {
        return decList;
    }
    public void setDecList(DecList decList) {
        this.decList = decList;
    }

    public CompoundStmt getCompoundStmt() {
        return compoundStmt;
    }
    public void setCompoundStmt(CompoundStmt compoundStmt) {
        this.compoundStmt = compoundStmt;
    }

    public int getLine() {
        return line;
    }
    public void setLine(int line) {
        this.line = line;
    }

    public String getName() {

        if (declarator != null && declarator.getDirectDec() != null) {
            return declarator.getDirectDec().getInner().getIdentifierToken().getName();
        }
        return "<unknown>";
    }

    public main.ast.nodes.expr.Identifier getIdentifierToken() {
        return declarator.getDirectDec().getIdentifierToken();
    }

    public CompoundStmt getBody() {
        return compoundStmt;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FunctionDefinition)) return false;
        FunctionDefinition that = (FunctionDefinition) o;
        return line == that.line
                && Objects.equals(decSpecifiers, decSpecifiers)
                && Objects.equals(declarator, that.declarator)
                && Objects.equals(decList, that.decList)
                && Objects.equals(compoundStmt, that.compoundStmt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(decSpecifiers, declarator, decList, compoundStmt, line);
    }
}
