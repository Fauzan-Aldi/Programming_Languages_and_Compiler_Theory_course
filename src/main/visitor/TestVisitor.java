package main.visitor;

import com.sun.jdi.IntegerType;
import main.ast.nodes.ExternalDeclaration.DecList;
import main.ast.nodes.ExternalDeclaration.ExternalDeclaration;
import main.ast.nodes.ExternalDeclaration.FunctionDefinition;
import main.ast.nodes.For.ForCondition;
import main.ast.nodes.For.ForDec;
import main.ast.nodes.For.ForExpr;
import main.ast.nodes.Program;
import main.ast.nodes.Stmt.*;
import main.ast.nodes.TranslationUnit;
import main.ast.nodes.declaration.*;
import main.ast.nodes.declaration.designator.ArrayDesignator;
import main.ast.nodes.declaration.designator.Designation;
import main.ast.nodes.declaration.MemberDesignator;
import main.ast.nodes.expr.*;
import main.ast.nodes.type.*;
import main.visitor.nameAnalyzer.NameAnalyzer;

import java.util.ArrayDeque;
import java.util.Deque;

public class TestVisitor extends Visitor<Void> {
    @Override public Void visit(InitDeclarator node) { return null; }
    @Override public Void visit(DeclarationSpecifier node) { return null; }

    private  Deque<Integer> indentStack = new ArrayDeque<>();
    private NameAnalyzer nameAnalyzer;
    @Override public Void visit(TypeSpecifier n)      { return null; }
    @Override public Void visit(SpecifierQualifierList n)      { return null; }


    public TestVisitor() {
        indentStack.push(0);
    }

    public TestVisitor(NameAnalyzer na) {
        indentStack.push(0);
        this.nameAnalyzer = na;
    }

    private int currentLevel() { return indentStack.peek(); }

    private void enterLevel(int lvl) {
        indentStack.push(lvl);
    }

    private void leaveLevelsDownTo(int target) {
        while (currentLevel() > target) {
            indentStack.pop();
        }
    }


    @Override
    public Void visit(Literal lit) {
        return null;
    }

    @Override
    public Void visit(Program p) {
        indentStack.push(0);
        p.getTranslationUnit().accept(this);
        indentStack.pop();
        return null;
    }


    private void adjustIndent(int indent) {
        int prev = indentStack.peek();
        if (indent > prev) {
            indentStack.push(indent);
        } else if (indent < prev) {
            while (indentStack.size() > 1 && indentStack.peek() > indent) {
                int exited = indentStack.pop();
            }
        }
    }

    @Override
    public Void visit(Main m) {
        for (Stmt s: m.getStmts()) s.accept(this);
        return null;
    }

    @Override public Void visit(DirectDec node) {
        return null;
    }

    @Override
    public Void visit(FuncDec f) {
        String funcName = f.getDeclSpecifiers().get(1).toString();

        int usefulParamCount = 0;
        if (nameAnalyzer != null && nameAnalyzer.getUsefulParamCount().containsKey(funcName)) {
            usefulParamCount = nameAnalyzer.getUsefulParamCount().get(funcName);
        }
//        System.out.println("dddd"+ f.getDeclSpecifiers().size());

        System.out.println("Line "+ (f.getBody().getLine())+":" +" Stmt function " + funcName + " = "
                          + f.getBody().getBlockItems().size() + " " + usefulParamCount);

        f.getBody().accept(this);

        return null;
    }

    @Override
    public Void visit(VarDec v) {

//        System.out.println(
//                "Line " + v.getLine()
//                        + ": Stmt declaration " + v.getName()
//                        + (v.getInit() != null
//                        ? " = " + v.getRight().toString()
//                        : "")
//        );

        if (v.getInit() != null) {
            v.getInit().accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Assign a) {
        a.getRightHand().accept(this);
        return null;
    }

    @Override
    public Void visit(IfStmt i) {
//        System.out.println("Line "+ (i.getCond().getLine())+":" +" Expr " + i.getCond().toString());

        if (i.getCond()!=null) {i.getCond().accept(this);}

        i.getThenBranch().accept(this);


        if (i.getElseBranch() != null ) {
            i.getElseBranch().accept(this);
        }
        return null;

    }

    @Override
    public Void visit(WhileStmt w) {
        w.getCond().accept(this);
        w.getBody().accept(this);
        return null;
    }

    @Override
    public Void visit(ForStmt f) {
        if (f.getInit()   != null) f.getInit().accept(this);
        if (f.getCond()   != null) f.getCond().accept(this);
        if (f.getUpdate() != null) f.getUpdate().accept(this);
        f.getBody().accept(this);
//        System.out.println("Line "+ (f.getLine())+":" +" Stmt for " + f.getBody().getStatements().size());

        return null;
    }

    @Override
    public Void visit(ReturnStmt r) {
//        System.out.println(
//                "Line " + r.getLine()
//                        + ": Stmt return "
//                        + (r.getExpr() != null
//                        ? r.getExpr().toString()
//                        : "")
//        );
        if (r.getExpr() != null) {
            r.getExpr().accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Return r) {
//        System.out.println(
//                "Line " + r.getLine()
//                        + ": Stmt return"
//                        + (r.getReturn_value() != null
//                        ? " " + r.getReturn_value().toString()
//                        : "")
//        );
        if (r.getReturn_value() != null) {
            r.getReturn_value().accept(this);
        }
        return null;
    }

    private void handleIndent(BlockItem bi) {
        int itemIndent = bi.getIndent();
        int curIndent  = currentLevel();

        if (itemIndent > curIndent) {
            enterLevel(itemIndent);
        } else if (itemIndent < curIndent) {
            leaveLevelsDownTo(itemIndent);
        }
    }


    @Override
    public Void visit(CompoundStmt cs) {
        int currentIndent = indentStack.peek();
        indentStack.push(currentIndent);
        for (BlockItem bi: cs.getBlockItems()) {
            bi.accept(this);
        }
        int popped = indentStack.pop();
        return null;
    }


    @Override
    public Void visit(BlockItem bi) {
        int indent = bi.getIndent();
        adjustIndent(indent);

        if (bi.getStmt() != null) {
            bi.getStmt().accept(this);
        } else if (bi.getDeclaration() != null) {
            bi.getDeclaration().accept(this);
        }
        return null;
    }


    @Override public Void visit(SelectionStmt node) {
        if (node.getCondition() != null) {
//            System.out.println(
//                    "Line " + node.getCondition().getLine()
//                            + ": Expr " + node.getCondition().toString()
//            );
            node.getCondition().accept(this);
        }

        if (node.getThenStmt() != null) {
//            System.out.println(
//                    "Line " + node.getLine()
//                            + ": Stmt selection = " + node.getThenStmt().toString()
//            );
            node.getThenStmt().accept(this);
        }

        Stmt elseStmt = node.getElseStmt();
        if (elseStmt != null) {
            if (!(elseStmt instanceof CompoundStmt)) {
                elseStmt.accept(this);
            }
            else {
//                System.out.println(
//                        "Line " + node.getElseStmt().getLine()
//                                + ": Stmt selection = " + elseStmt.toString()
//                );
                elseStmt.accept(this);
            }
        }



        return null; }


    @Override public Void visit(JumpStmt js) {
//        System.out.println(
//                "Line " + js.getLine()
//                        + ": Expr "+ js.getReturnExpr().toString());

        if (js.getReturnExpr()!=null)
            js.getReturnExpr().accept(this);
        return null;
    }

    @Override public Void visit(Expr node) {
        return null; }
    @Override public Void visit(Constant node) { return null; }
    @Override public Void visit(TIExpr tie)                 { tie.getTypeName().accept(this); tie.getInitList().accept(this); return null; }
    @Override public Void visit(ArrayIndexing ai)          { ai.getArray().accept(this); ai.getIndex().accept(this); return null; }
    @Override public Void visit(FuncCall fc) { return null; }
    @Override public Void visit(AbstractDec fc) { return null; }
    @Override public Void visit(PrefixExpr pe)             {
        return null; }
    @Override public Void visit(UnaryOperator uo)          { return null; }
    @Override public Void visit(CastExpr ce)               { if (ce.getTypeName()!=null) ce.getTypeName().accept(this); if (ce.getNested()!=null) ce.getNested().accept(this); if (ce.getExpr()!=null) ce.getExpr().accept(this); return null; }
    @Override public Void visit(ExprCast ec)               { ec.getCastExpr().accept(this); return null; }
    @Override public Void visit(Initializer node) { return null; }

    @Override
    public Void visit(IterStmt it) {
        if ("for".equals(it.getType())) {
            int line = it.getLine();
            ForCondition fc = it.getForCondition();

//            String initStr = fc.getForDec() != null
//                    ? fc.getForDec().toString()
//                    : "";
//            System.out.println("Line " + line + ": Expr " + initStr);

//            if (fc.getFirstExpr() != null) {
//                for (Expr e : fc.getFirstExpr().getExpressions()) {
//                    System.out.println("Line " + line + ": Expr " + e.toString());
//                }
//            } else {
//                System.out.println("Line " + line + ": Expr ");
//            }
//
//            if (fc.getSecondExpr() != null) {
//                for (Expr e : fc.getSecondExpr().getExpressions()) {
//                    System.out.println("Line " + line + ": Expr " + e.toString());
//                }
//            } else {
//                System.out.println("Line " + line + ": Expr ");
//            }
//
            Stmt body = it.getStmt();
            int stmtCount = (body instanceof CompoundStmt)
                    ? ((CompoundStmt) body).getBlockItems().size()
                    : 1;
            System.out.println("Line " + line + ": Stmt iteration for = " + stmtCount);
        }

        if (it.getForCondition() != null) it.getForCondition().accept(this);
        if (it.getStmt()          != null) it.getStmt().accept(this);
        return null;
    }


    @Override public Void visit(ArgExpr node) { return null; }
    @Override public Void visit(AssignmentOp node) {
//        System.out.println("Line " + node.getLine() + ":" + node.toString());
        return null; }
    @Override public Void visit(ForCondition node) { return null; }
    @Override public Void visit(InitDeclaratorList node) {
//        if(node.getInitDeclarators().size()==1){        System.out.println("Line " + node.getLine() + ": Expr " + node.toString());
//        }
        return null; }

    @Override public Void visit(ForDec node) { return null; }
    @Override public Void visit(main.ast.nodes.declaration.Designation node) { return null; }

    @Override public Void visit(ForExpr node) { return null; }
    @Override public Void visit(DeclarationSpecifiers node) {

        return null; }

    @Override public Void visit(Stmt node) { return null; }

    @Override
    public Void visit(FunctionDefinition node) {
        DirectDec dd = node.getDeclarator().getDirectDec();
        Identifier id = dd.getInner().getIdentifierToken();
        String funcName = id.getName();
        int line       = id.getLine();
//        System.out.println(node.getDeclarator().getDirectDec().getIdentifierList().getIdentifiers().size());

        int totalParams = 0;
        ParameterList pl = dd.getParameterList();
        if (pl != null) {
            totalParams = pl.getParameters().size();
//            System.out.println("kkkkk"+totalParams);

        }

        int usefulParams = 0;
        if (nameAnalyzer != null) {
            Integer u = nameAnalyzer.getUsefulParamCount().get(funcName);
            if (u != null) usefulParams = u;
        }

        int stmtCount = node.getCompoundStmt().getBlockItems().size();

        System.out.printf(
                "Line %d: Stmt function %s = %d %d%n",
                line, funcName, stmtCount, totalParams
        );

        node.getCompoundStmt().accept(this);
        return null;
    }

    @Override
    public Void visit(ExternalDeclaration node) {

        if (node.getDeclaration() != null) {
            node.getDeclaration().accept(this);
        }
        if (node.getFunctionDefinition() != null) {
            node.getFunctionDefinition().accept(this);
        }
        return null;
    }


    @Override public Void visit(DecList node) { return null; }
    @Override public Void visit(ParameterDec node) { return null; }

    @Override public Void visit(TranslationUnit node) {

        for (ExternalDeclaration e: node.getExternalDeclarations()) e.accept(this);
        return null; }
    @Override public Void visit(Declarator node) { return null; }
    @Override
    public Void visit(Declaration node) {
        node.getSpecifiers().accept(this);

        if (node.getInitDecList() != null) {
            node.getInitDecList().accept(this);
        }

        return null;
    }

    @Override public Void visit(CondExpr  node) { return null; }
    @Override public Void visit(TypeName  node) { return null; }

    @Override
    public Void visit(FuncCallStmt c) {
        for (Expr arg: c.getCall().getArgs()) arg.accept(this);
        return null;
    }

    @Override
    public Void visit(BlockStmt b) {
        if (b.getStatements() != null) {


            for (Stmt s: b.getStatements()) {
                if (s != null) s.accept(this);
            }
        }
        return null;

    }

    @Override
    public Void visit(ExprStmt e) {
        if (e.getExpr() != null) {

//            System.out.println(
//                    "Line " + e.getExpr().getLine()
//                            + ": Expr " + e.toString()
//            );

            e.getExpr().accept(this);
        }

        return null;
    }



    @Override public Void visit(BinaryExpr be) {
        be.getLeft().accept(this);
        be.getRight().accept(this);

        return null;
    }

    @Override public Void visit(UnaryExpr ue) {
        ue.getOperand().accept(this);
        return null;
    }

    @Override public Void visit(FuncCallExpr fc) {

        return null;
    }

    @Override public Void visit(Identifier id) {
        return null;
    }

    @Override public Void visit(IntType v) { return null; }

    @Override public Void visit(DoubleType v) { return null; }
    @Override public Void visit(InitializerList v) { return null; }

    @Override public Void visit(BoolType v) { return null; }
    @Override public Void visit(StringType v) { return null; }
    @Override public Void visit(FloatType v) { return null; }
    @Override public Void visit(ShortType v) { return null; }
    @Override public Void visit(SignedType v) { return null; }
    @Override public Void visit(UnsignedType v) { return null; }
    @Override public Void visit(VoidType v) { return null; }
    @Override public Void visit(InitializerListExpr v) { return null; }
    @Override public Void visit(TypedefSpecifier v) { return null; }
    @Override public Void visit(ConstSpecifier v) { return null; }
    @Override public Void visit(ArrayAbstractDeclarator v) { return null; }
    @Override public Void visit(FunctionAbstractDeclarator v) { return null; }
    @Override public Void visit(Designation v) { return null; }
    @Override public Void visit(ArrayDesignator v) { return null; }
    @Override public Void visit(MemberDesignator v) { return null; }
    @Override public Void visit(IdentifierType v) { return null; }
    @Override public Void visit(ArrayIndexExpr v) { return null; }
    @Override public Void visit(CommaExpr v) { return null; }
    @Override public Void visit(CharType v) { return null; }
    @Override public Void visit(LongType v) { return null; }
    @Override public Void visit(IntegerType v) { return null; }
    @Override public Void visit(ConditionalExpr v) { return null; }


    @Override
    public Void visit(AssignExpr v) {

        v.getLeft().accept(this);
        v.getRight().accept(this);
        return null;
    }





}
