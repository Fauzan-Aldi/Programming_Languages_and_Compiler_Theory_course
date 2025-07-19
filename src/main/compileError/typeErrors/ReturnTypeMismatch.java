package main.compileError.typeErrors;

import main.compileError.CompileError;

public class ReturnTypeMismatch extends CompileError {
    public ReturnTypeMismatch(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> return type mismatch";
    }
}
