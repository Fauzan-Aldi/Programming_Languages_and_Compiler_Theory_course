package main.ast.nodes.For;

import main.ast.nodes.Node;
import main.ast.nodes.declaration.DeclarationSpecifiers;
import main.ast.nodes.declaration.InitDeclaratorList;
import main.visitor.IVisitor;

/**
 * Represents the initialization declaration part of a for-loop.
 */
public class ForDec extends Node {

    private final DeclarationSpecifiers declarationSpecs;
    private InitDeclaratorList initDecList;   // may be null

    public ForDec(DeclarationSpecifiers specs) {
        this.declarationSpecs = specs;
    }

    public DeclarationSpecifiers getDeclarationSpecifiers() {
        return declarationSpecs;
    }


    public void setInitDecList(InitDeclaratorList list) {
        this.initDecList = list;
    }

    public DeclarationSpecifiers getDeclarationSpecs() {
        return declarationSpecs;
    }

    public InitDeclaratorList getInitDecList() {
        return initDecList;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(declarationSpecs.toString());
        if (initDecList != null) {
            sb.append(" ");
            sb.append(initDecList.toString());
        }
        return sb.toString();
    }
}

