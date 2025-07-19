package main.ast.nodes;

import main.ast.nodes.ExternalDeclaration.ExternalDeclaration;
import main.ast.nodes.declaration.FuncDec;
import main.ast.nodes.declaration.Main;
import main.ast.nodes.declaration.VarDec;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program extends Node {
    private Main main;
    private final List<FuncDec> funcDecs;
    private final List<VarDec> varDecs;
    private TranslationUnit translationUnit;
    private final List<ExternalDeclaration> externals = new ArrayList<>();

    public void setTranslationUnit(TranslationUnit tu) {
        this.translationUnit = tu;
    }
    public TranslationUnit getTranslationUnit() {
        return translationUnit;
    }

    public void addExternalDeclaration(ExternalDeclaration ed) {
        externals.add(ed);
    }
    public List<ExternalDeclaration> getExternalDeclarations() {
        return externals;
    }

    public Program() {
        this.main     = new Main();
        this.funcDecs = new ArrayList<>();
        this.varDecs  = new ArrayList<>();
    }


    public Program(Main main, List<FuncDec> funcDecs, List<VarDec> varDecs) {
        this.main     = main != null ? main : new Main();
        this.funcDecs = new ArrayList<>(funcDecs != null ? funcDecs : Collections.emptyList());
        this.varDecs  = new ArrayList<>(varDecs != null ? varDecs : Collections.emptyList());
    }

    public void addFuncDec(FuncDec f) {
        if (f != null) {
            this.funcDecs.add(f);
        }
    }

    public void addVarDec(VarDec v) {
        if (v != null) {
            this.varDecs.add(v);
        }
    }

    public Main getMain() {
        return main;
    }

    public void setMain(Main main) {
        this.main = main != null ? main : new Main();
    }

    public List<FuncDec> getFuncDecs() {
        return Collections.unmodifiableList(funcDecs);
    }

public List<VarDec> getVarDecs() {
        return Collections.unmodifiableList(varDecs);
}

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Program(funcs=" + funcDecs + ", vars=" + varDecs + ", main=" + main + ")";
    }
}
