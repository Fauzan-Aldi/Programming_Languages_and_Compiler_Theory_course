package main.ast.nodes.declaration;

import main.ast.nodes.expr.Identifier;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.AbstractMap;


public class DeclarationSpecifiers {
    private final List<DeclarationSpecifier> list = new ArrayList<>();
    private int line;

    public void addDeclarationSpecifier(DeclarationSpecifier d) {
        list.add(d);
    }

    public List<DeclarationSpecifier> getSpecifiers() {
        return list;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public int getLine() {
        return line;
    }

    /**
     * Builds a (type, name) pair:
     * - key:  the combined type string ("int const", etc.)
     * - value: the Identifier name from the Declarator (or null)
     */
    public AbstractMap.SimpleEntry<String,String> getTypeAndName(Declarator decl) {
        // 1) make the type string
        String typeStr = this.toString();
        // 2) extract the identifier from the declarator
        String name = null;
        if (decl != null && decl.getDirectDec() != null) {
            DirectDec dd = decl.getDirectDec();
            Identifier id = dd.getIdentifierToken();
            if (id == null && dd.getInner() != null) {
                id = dd.getInner().getIdentifierToken();
            }
            name = (id != null ? id.getName() : null);
        }
        return new AbstractMap.SimpleEntry<>(typeStr, name);
    }

    @Override
    public String toString() {
        if (list.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (DeclarationSpecifier d : list) {
            sb.append(d.toString()).append(" ");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
