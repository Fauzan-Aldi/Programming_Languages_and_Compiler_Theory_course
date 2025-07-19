package main.ast.nodes.type;

import main.visitor.IVisitor;

public class BoolType extends Type {
    private boolean bool_val;

    public BoolType(String bool_val) {
        this.bool_val = bool_val.equals("true");
    }

    public BoolType() {
    }

    public boolean get_bool_val() {
        return this.bool_val;
    }

    public String getType() {
        return "bool";
    }

    public void set_bool_val(boolean bool_val) {
        this.bool_val = bool_val;
    }

    @Override
    public String toString() {
        return "BoolValue:" + String.valueOf(this.bool_val);
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
