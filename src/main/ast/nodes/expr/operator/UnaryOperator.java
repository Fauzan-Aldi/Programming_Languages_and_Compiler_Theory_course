package main.ast.nodes.expr.operator;

public enum UnaryOperator {
    PREFIX_INCREMENT("++"),
    PREFIX_DECREMENT("--"),
    POSTFIX_INCREMENT("++"),
    POSTFIX_DECREMENT("--"),

    ADDRESS_OF("&"),
    DEREFERENCE("*"),

    UNARY_PLUS("+"),
    UNARY_MINUS("-"),

    BITWISE_NOT("~"),
    LOGICAL_NOT("!");

    private final String opText;

    UnaryOperator(String opText) {
        this.opText = opText;
    }

    public String getOp() {
        return opText;
    }

    public static UnaryOperator fromOp(String text) {
        for (UnaryOperator op : values()) {
            if (op.opText.equals(text)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Unknown unary operator: " + text);
    }

    @Override
    public String toString() {
        return opText;
    }
}