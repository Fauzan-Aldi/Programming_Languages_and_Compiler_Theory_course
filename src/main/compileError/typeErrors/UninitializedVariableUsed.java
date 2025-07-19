package main.compileError.typeErrors;

import main.compileError.CompileError;

public class UninitializedVariableUsed extends CompileError {
    public UninitializedVariableUsed(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> uninitialized variable used";
    }
}
