package main.visitor;

import main.ast.nodes.Program;
import main.ast.nodes.Stmt.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.declaration.VarDec;
import main.ast.nodes.expr.*;
import main.ast.nodes.type.BoolType;
import main.ast.nodes.type.DoubleType;
import main.ast.nodes.type.IntType;
import main.ast.nodes.type.StringType;

public abstract class Visitor<T> implements IVisitor<T> {
    @Override
    public T visit(Program program) {
        return null;
    }
    public T visit(Main main) {
        return null;
    }

    public T visit(FuncDec funcDec) {
        return null;
    }

    public T visit(Assign assign) {
        return null;
    }
    public T visit(VarDec varDec) {
        return null;
    }
    public T visit(IfStmt ifStmt) {
        return null;
    }
    public T visit(FuncCallStmt funcCall) {
        return null;
    }
    public T visit(UnaryExpr unaryExpr) {
        return null;
    }
    public T visit(BinaryExpr binaryExpr) {
        return null;
    }
    public T visit(Identifier identifier) {
        return null;
    }

    public T visit(IntType int_Val) {
        return null;
    }
    public T visit(StringType string_val){return null;}
    public T visit(BoolType bool_val){return null;}
    public T visit(DoubleType double_vals){return null;}
    public T visit(FuncCallExpr func_call_expr){
        return null;
    }
    public T visit(Return the_return){
        return null;
    }
    public T visit(ArgumentListExpr argumentListExpr){return null;}
    public T visit(CastExpr castExpr){return null;}
    public T visit(BreakStmt breakStmt){return null;}
    public T visit(ContinueStmt continueStmt){return null;}

}
