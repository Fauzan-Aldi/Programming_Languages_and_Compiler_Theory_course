package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

public class Declaration extends Node {
    private final DeclarationSpecifiers specifiers;
    private InitDeclaratorList initDecList;   // may be null

    public Declaration(DeclarationSpecifiers specs) { this.specifiers = specs; }
    public DeclarationSpecifiers getSpecifiers()           { return specifiers; }
    public InitDeclaratorList    getInitDecList()          { return initDecList; }
    public void setInitDecList(InitDeclaratorList list)    { this.initDecList = list; }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(specifiers.toString());

        if (initDecList != null) {
            sb.append(" ").append(initDecList.toString());
        }
        return sb.toString();
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
