package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;

import java.util.Objects;

public class ConstSpecifier extends DeclarationSpecifier {

    public ConstSpecifier() {
        super(-1, -1);
    }

    public ConstSpecifier(Token tok) {
        super(tok.getLine(), tok.getCharPositionInLine());
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "const";
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ConstSpecifier;
    }

    @Override
    public int hashCode() {
        return Objects.hash("const");
    }
}
