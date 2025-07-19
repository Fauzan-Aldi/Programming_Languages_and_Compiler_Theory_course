package main.compileError.typeErrors;

import main.compileError.CompileError;

public class UserControlledMalloc extends CompileError {
    public UserControlledMalloc(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> user-controlled value used in malloc";
    }
}
