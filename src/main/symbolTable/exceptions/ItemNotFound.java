package main.symbolTable.exceptions;

public class ItemNotFound extends Exception {
    public ItemNotFound() { super(); }

    public ItemNotFound(String key) {
        super("No item with key \"" + key + "\" found in this symbol table");
    }
}
