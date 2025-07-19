// src/main/symbolTable/exceptions/ItemAlreadyExists.java
package main.symbolTable.exceptions;

public class ItemAlreadyExists extends Exception {
    public ItemAlreadyExists() { super(); }
    public ItemAlreadyExists(String key) {
        super("Symbol table already contains an item with key \"" + key + "\"");
    }
}
