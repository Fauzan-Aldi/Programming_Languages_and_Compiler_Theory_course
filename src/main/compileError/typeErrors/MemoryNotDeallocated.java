package main.compileError.typeErrors;

import main.compileError.CompileError;

public class MemoryNotDeallocated extends CompileError {
    public MemoryNotDeallocated(int line) {
        this.line = line;
    }

    public String getErrorMessage() {
        return "Line:" + this.line + " -> memory not deallocated";
    }
}
