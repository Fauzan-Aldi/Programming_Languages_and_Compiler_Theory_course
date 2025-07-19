package main.ast.nodes.expr;

import main.ast.nodes.Node;
import main.visitor.IVisitor;
import org.antlr.v4.runtime.Token;
import java.util.Objects;

public class FuncCall extends Expr {
    private Expr    function;
    private ArgExpr arguments;
    private Identifier functionName;

    public FuncCall(Expr function, ArgExpr arguments, Token token) {
        super(token.getLine(), token.getCharPositionInLine());
        this.function  = Objects.requireNonNull(function);
        this.arguments = arguments;
        if (function instanceof Identifier) {
            this.functionName = (Identifier) function;
        }
    }

    public FuncCall(Expr function, ArgExpr arguments) {
        super();
        this.function  = Objects.requireNonNull(function);
        this.arguments = arguments;
        if (function instanceof Identifier) {
            this.functionName = (Identifier) function;
        }
    }

    public Identifier getFunctionName() {
        return functionName;
    }

    public Expr getFunction() {
        return function;
    }

    public ArgExpr getArguments() {
        return arguments;
    }

    public void setArguments(ArgExpr arguments) {
        this.arguments = arguments;
    }

    public Identifier getName() {
        return functionName;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (functionName != null) {
            sb.append(functionName.getName());
        } else {
            sb.append(function.toString());
        }
        sb.append("(");
        if (arguments != null) {
            sb.append(arguments.toString());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FuncCall)) return false;
        FuncCall that = (FuncCall) o;
        return getLine() == that.getLine()
                && getColumn() == that.getColumn()
                && Objects.equals(function, that.function)
                && Objects.equals(arguments, that.arguments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getLine(), getColumn(), function, arguments);
    }
}
