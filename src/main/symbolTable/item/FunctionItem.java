package main.symbolTable.item;

import main.ast.nodes.declaration.FuncDec;
import main.ast.nodes.type.Type;
import main.symbolTable.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public class FunctionItem extends SymbolTableItem {
    public static final String START_KEY = "Function:";
    public List<Type> getParamTypes() {
        List<Type> params = new ArrayList<>(argumentTypes.size() + defaultArgumentTypes.size());
        params.addAll(argumentTypes);
        params.addAll(defaultArgumentTypes);
        return params;
    }

    private SymbolTable functionSymbolTable;

    private final FuncDec functionDeclaration;

    private final List<Type> argumentTypes = new ArrayList<>();

    private List<Type> defaultArgumentTypes = new ArrayList<>();

    public FunctionItem(FuncDec functionDeclaration) {
        this.functionDeclaration = functionDeclaration;
        this.name = functionDeclaration.getFunctionName().getName();
    }

    public SymbolTable getFunctionSymbolTable() {
        return functionSymbolTable;
    }

    public void setFunctionSymbolTable(SymbolTable functionSymbolTable) {
        this.functionSymbolTable = functionSymbolTable;
    }

    public FuncDec getFunctionDeclaration() {
        return functionDeclaration;
    }

    public List<Type> getArgumentTypes() {
        List<Type> result = new ArrayList<>(argumentTypes);

        int numDefault = defaultArgumentTypes.size();
        int seen       = argumentTypes.size();
        int totalParams = functionDeclaration.getBody().getBlockItems().size();

        int start = numDefault - (totalParams - seen);
        if (start < 0) start = 0;

        result.addAll(defaultArgumentTypes.subList(start, numDefault));
        return result;
    }

    public void setArgumentTypes(List<Type> argumentTypes) {
        this.argumentTypes.clear();
        this.argumentTypes.addAll(argumentTypes);
    }

    public List<Type> getDefaultArgumentTypes() {
        return defaultArgumentTypes;
    }

    public void setDefaultArgumentTypes(List<Type> defaultArgumentTypes) {
        this.defaultArgumentTypes = defaultArgumentTypes;
    }

    @Override
    public String getKey() {
        return START_KEY + this.name;
    }
}
