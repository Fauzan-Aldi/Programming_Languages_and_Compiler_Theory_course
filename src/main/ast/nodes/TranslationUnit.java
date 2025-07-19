// src/main/java/main/ast/nodes/TranslationUnit.java
package main.ast.nodes;

import main.ast.nodes.ExternalDeclaration.ExternalDeclaration;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class TranslationUnit extends Node {
    private final List<ExternalDeclaration> declarations = new ArrayList<>();

    public void addExternalDeclaration(ExternalDeclaration ed) {
        declarations.add(ed);
    }
    public List<ExternalDeclaration> getExternalDeclarations() {
        return declarations;
    }
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

}
