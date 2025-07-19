package main.compileError.typeErrors;

import main.compileError.CompileError;

public class ArgumentTypeMismatch extends CompileError {
    public ArgumentTypeMismatch(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> argument type mismatch";
    }
}
