package main.ast.nodes;

import main.visitor.IVisitor;

public abstract class Node {
    private int line;
    private int indentLevel;
    private Node parent;
    public void   setParent(Node p) { this.parent = p; }
    public Node   getParent()       { return parent; }

    public void setLine(int line) {
        this.line = line;
    }

    public int getLine() {
        return this.line;
    }

    public int getIndentLevel() {
        return indentLevel;
    }

    public void setIndentLevel(int indentLevel) {
        this.indentLevel = indentLevel;
    }

        private final int column;

        protected Node(int line, int column) {
            this.line   = line;
            this.column = column;
        }

        protected Node() {
            this.line   = -1;
            this.column = -1;
        }


        public int getColumn() {
            return column;
        }



    public abstract <T> T accept(IVisitor<T> visitor);
}
