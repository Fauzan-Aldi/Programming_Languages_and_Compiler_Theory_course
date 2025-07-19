package main.compileError.typeErrors;

import main.compileError.CompileError;

public class TypeMismatchInExpression extends CompileError {
    public TypeMismatchInExpression(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> type mismatch in expression";
    }
}
