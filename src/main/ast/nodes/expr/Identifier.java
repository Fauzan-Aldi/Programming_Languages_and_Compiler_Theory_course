package main.ast.nodes.expr;

import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;
import main.visitor.nameAnalyzer.NameAnalyzer.SymbolInfo;

public class Identifier extends Expr {
    private String name;
    private final int line;
    private final int column;

    private SymbolInfo resolvedSymbol;

    public Identifier(String name, int line, int column) {
        super(line, column);
        this.name = name;
        this.line = line;
        this.column = column;
    }

    public Identifier(Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.name = token.getText();
        this.line = token.getLine();
        this.column = token.getCharPositionInLine();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public void setResolvedSymbol(SymbolInfo symbol) {
        this.resolvedSymbol = symbol;
    }

    public SymbolInfo getResolvedSymbol() {
        return resolvedSymbol;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Identifier)) return false;
        Identifier that = (Identifier) o;
        return line == that.line
                && column == that.column
                && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + line;
        result = 31 * result + column;
        return result;
    }
}
