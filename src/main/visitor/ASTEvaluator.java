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

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ASTEvaluator extends Visitor<Void> {
    @Override public Void visit(ParameterDec node) { return null; }
    @Override public Void visit(Initializer node) { return null; }
    @Override public Void visit(InitDeclarator node) { return null; }
    @Override public Void visit(TypeSpecifier n)      { return null; }
    @Override public Void visit(SpecifierQualifierList n)      { return null; }
    @Override public Void visit(DeclarationSpecifier node) { return null; }

    private final Deque<CompoundStmt> compoundStack = new ArrayDeque<>();
    private final Deque<List<BlockItem>> blockStack = new ArrayDeque<>();

    private final Deque<Integer> indentStack = new ArrayDeque<>();

    private final Deque<List<String>> logStack = new ArrayDeque<>();
    private final Deque<String> headerStack = new ArrayDeque<>();
    private static final class Placeholder {
        final int index;
        final String header;
        final int indent;

        Placeholder(int index, String header, int indent) {
            this.index = index;
            this.header = header;
            this.indent = indent;
        }
    }

    private final List<String> instructions = new ArrayList<>();
    private final Deque<Placeholder> placeholderStack = new ArrayDeque<>();

    public void TestVisitorFlatList() {
        indentStack.push(0);
    }

    private int curIndent() { return indentStack.peek(); }
    private void pushIndent(int lvl) { indentStack.push(lvl); }
    private void popIndent() { indentStack.pop(); }

    private void addInstruction(String line) {
        instructions.add(line);
    }

    private void beginCounted(String header) {
        Placeholder ph = new Placeholder(instructions.size(), header, curIndent());
        placeholderStack.push(ph);
        instructions.add(header);
    }
    private void wrapAndPopOneLevel() {
        List<BlockItem> finished = blockStack.pop();
        CompoundStmt cs = new CompoundStmt(finished);

        indentStack.pop();

        BlockItem wrapper = new BlockItem();
        wrapper.setStmt(cs);
        wrapper.setIndent(indentStack.peek());
        blockStack.peek().add(wrapper);
    }

    private BlockItem wrap(CompoundStmt cs, int parentIndent) {
        BlockItem wrapper = new BlockItem();
        wrapper.setStmt(cs);
        wrapper.setIndent(parentIndent);
        return wrapper;
    }

    private void place(BlockItem bi) {
        int indent = bi.getIndent();
        int topInd  = indentStack.peek();

        if (indent < topInd) {
            CompoundStmt closed = compoundStack.pop();
            indentStack.pop();
            compoundStack.peek().addBlockItem(
                    wrap(closed, indentStack.peek())
            );
            return;
        }
        if (bi.getStmt() != null) {
            bi.getStmt().accept(this);
        } else if (bi.getDeclaration() != null) {
            bi.getDeclaration().accept(this);
        }

    }


    private void endCounted() {
        Placeholder ph = placeholderStack.pop();
        int size = instructions.size() - ph.index - 1;
        instructions.set(ph.index, ph.header + " = " + size);
    }

    private void beginBlock(String header) {
        headerStack.push(header);
        logStack.push(new ArrayList<>());
    }

    private void endBlock() {
        String header = headerStack.pop();
        List<String> lines = logStack.pop();

        System.out.println(header + " = " + lines.size());

        for (String ln : lines) System.out.println(ln);
    }

    private void logCurrent(String msg) {
        if (logStack.isEmpty()) logStack.push(new ArrayList<>());
        logStack.peek().add(msg);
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
        System.out.println("sssssssssssssssssssssssssssssssssssssssssssss");

        p.getTranslationUnit().accept(this);
        instructions.forEach(System.out::println);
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
    @Override public Void visit(DirectDec     node) {
        return null;
    }
    @Override
    public Void visit(FuncDec f) {
        System.out.println("Line "+ (f.getBody().getLine())+":" +" Stmt function " + f.getDeclSpecifiers().get(1) + " = " + f.getBody().getBlockItems().size());

        f.getBody().accept(this);

        return null;
    }

    @Override
    public Void visit(VarDec v) {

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

        return null;
    }

    @Override
    public Void visit(ReturnStmt r) {

        if (r.getExpr() != null) {
            r.getExpr().accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Return r) {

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
        compoundStack.push(cs);System.out.println(cs.getBlockItems().size());

        List<BlockItem> original = new ArrayList<>(cs.getBlockItems());
        indentStack.push(cs.getBlockItems().get(0).getIndent());
        int flag = 1;
        for (BlockItem bi : original) {
            int itemIndent = bi.getIndent();
            int currentIndent = curIndent();

            if (itemIndent >= currentIndent && flag==1) {
                System.out.println(itemIndent+"l"+currentIndent);
                cs.addBlockItem(bi);
            } else{
//                System.out.println(itemIndent+"ljjjjjj"+currentIndent);

                CompoundStmt parent = compoundStack.size() > 1
                        ? new ArrayDeque<>(compoundStack).descendingIterator().next()
                        : compoundStack.peek();
                parent.addBlockItem(bi);
                flag = 0;

            }

            bi.accept(this);
        }
        System.out.println("Line " + cs.getLine() + ":" + cs.getBlockItems().size());


        compoundStack.pop();
        return null;
    }
    @Override
    public Void visit(BlockItem bi) {
        place(bi);
        if (bi.getStmt() != null)      bi.getStmt().accept(this);
        else if (bi.getDeclaration() != null) bi.getDeclaration().accept(this);
        return null;
    }





    @Override public Void visit(SelectionStmt node) {
        if (node.getCondition() != null) {
            System.out.println(
                    "Line " + node.getCondition().getLine()
                            + ": Expr " + node.getCondition().toString()
            );

            node.getCondition().accept(this);
        }

        if (node.getThenStmt() != null) {
            System.out.println(
                    "Line " + node.getLine()
                            + ": Stmt selection = " + node.getThenStmt().toString()
            );

            node.getThenStmt().accept(this);
        }
        Stmt elseStmt = node.getElseStmt();
        if (elseStmt != null) {
            if (!(elseStmt instanceof CompoundStmt)) {
                elseStmt.accept(this);
            }
            else {


                elseStmt.accept(this);
            }
        }



        return null; }


    @Override public Void visit(JumpStmt js) {

        if (js.getReturnExpr()!=null)
            js.getReturnExpr().accept(this);
        return null;
    }
    @Override public Void visit(Expr node) {
        return null; }
    @Override public Void visit(Constant node) { return null; }
    @Override public Void visit(TIExpr tie)                 { tie.getTypeName().accept(this); tie.getInitList().accept(this); return null; }
    @Override public Void visit(ArrayIndexing ai)          { ai.getArray().accept(this); ai.getIndex().accept(this); return null; }
    @Override public Void visit(FuncCall fc)
    {
        return null; }
    @Override public Void visit(PrefixExpr pe)             {
        return null; }
    @Override public Void visit(UnaryOperator uo)          { return null; }
    @Override public Void visit(CastExpr ce)               { if (ce.getTypeName()!=null) ce.getTypeName().accept(this); if (ce.getNested()!=null) ce.getNested().accept(this); if (ce.getExpr()!=null) ce.getExpr().accept(this); return null; }
    @Override public Void visit(ExprCast ec)               { ec.getCastExpr().accept(this); return null; }

    @Override
    public Void visit(IterStmt is) {
        if (is.getForCondition() != null) {
            is.getForCondition().accept(this);
        } else if (is.getExpr() != null) {
            is.getExpr().accept(this);
        }
        if (is.getStmt() != null)
        {
            is.getStmt().accept(this);
        }
        return null;
    }

    @Override public Void visit(ArgExpr node) { return null; }
    @Override public Void visit(AssignmentOp node) {
        System.out.println("Line " + node.getLine() + ":" + node.toString());

        return null; }
    @Override public Void visit(ForCondition node) { return null; }
    @Override public Void visit(InitDeclaratorList node) {
        System.out.println("Line " + node.getLine() + ": Expr " + node.toString());
        return null; }

    @Override public Void visit(ForDec node) { return null; }
    @Override public Void visit(main.ast.nodes.declaration.Designation node) { return null; }

    @Override public Void visit(ForExpr node) { return null; }
    @Override public Void visit(DeclarationSpecifiers node) {
        return null; }

    @Override public Void visit(Stmt node) { return null; }


    @Override
    public Void visit(FunctionDefinition fn) {
        compoundStack.push(fn.getCompoundStmt());
        indentStack  .push(0);
        fn.getCompoundStmt().accept(this);


        System.out.println("Line " + fn.getLine() + ":" + fn.getCompoundStmt().getBlockItems().size());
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

            System.out.println(
                    "Line " + e.getExpr().getLine()
                            + ": Expr " + e.toString()
            );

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
    @Override public Void visit(AbstractDec v) { return null; }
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
