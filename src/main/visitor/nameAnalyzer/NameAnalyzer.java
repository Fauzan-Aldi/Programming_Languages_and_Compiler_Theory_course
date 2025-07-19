package main.visitor.nameAnalyzer;

import com.sun.jdi.IntegerType;
import main.ast.nodes.*;
import main.ast.nodes.For.ForCondition;
import main.ast.nodes.For.ForDec;
import main.ast.nodes.For.ForExpr;
import main.ast.nodes.Stmt.*;
import main.ast.nodes.declaration.designator.ArrayDesignator;
import main.ast.nodes.declaration.designator.Designation;
import main.ast.nodes.declaration.MemberDesignator;
import main.ast.nodes.expr.*;
import main.ast.nodes.ExternalDeclaration.*;
import main.ast.nodes.declaration.*;
import main.ast.nodes.type.*;

import main.ast.nodes.Program;
import main.ast.nodes.declaration.VarDec;
import main.visitor.Visitor;

import java.util.*;

public final class NameAnalyzer extends Visitor<Void> {
    private final Set<FuncCall> undeclaredCalls = new HashSet<>();

    private DeclarationSpecifiers currentDeclSpecs = null;
    private final Map<String, Node> declaredButMaybeUnused = new HashMap<>();
    private final Set<String> definitelyUsed = new HashSet<>();
    private boolean inTypedef = false;
    private boolean inConst   = false;
    private final Map<String, TypeName> typedefMap = new HashMap<>();
    private final Map<String, String>    constMap   = new HashMap<>();
    private final Map<FunctionDefinition, Integer> usefulParamCount = new HashMap<>();
    private final Map<String, DirectDec> directDeclarations = new HashMap<>();
    private final Map<String, Boolean> isArrayVar = new HashMap<>();

    private final Map<FunctionDefinition,Integer> declaredParamCount = new HashMap<>();

    @Override
    public Void visit(TypeSpecifier n) {
        String name = n.getName();

        if (typedefMap.containsKey(name)) {
             TypeName actual = typedefMap.get(name);
            n.setName(actual.getSpecifierList().getTypeSpecifier().getName());
        }
        return null;
    }


    @Override
    public Void visit(SpecifierQualifierList n) {
        if (n.getTypeSpecifier() != null) {
            n.getTypeSpecifier().accept(this);
        }
        if (n.getNext() != null) {
            n.getNext().accept(this);
        }
        return null;
    }

    @Override
    public Void visit(DeclarationSpecifier node) {
        String raw = node.getRawType();

        if ("typedef".equals(raw)) {

            inTypedef = true;
        } else if ("const".equals(raw)) {
            inConst = true;
        }

        if (node.getTypeSpecifier() != null) {

            node.getTypeSpecifier().accept(this);
        }

        return null;
    }



    private void pruneUnreachable(Program p) {
        if (!funcDefs.containsKey("main")) {
            return;
        }

        Set<String> reachable = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("main");
        reachable.add("main");

        while (!stack.isEmpty()) {
            String f = stack.pop();

            Set<String> callees = callGraph.getOrDefault(f, Collections.emptySet());
            if (!callees.isEmpty()) {
            }

            for (String g : callees) {
                if (funcDefs.containsKey(g) && reachable.add(g)) {
                    stack.push(g);
                }
            }
        }

        List<String> pruned = new ArrayList<>();
        p.getTranslationUnit()
                .getExternalDeclarations()
                .removeIf(ed -> {
//                    System.out.println("jjjjj");

                    FunctionDefinition fd = ed.getFunctionDefinition();
                    if (fd == null) return false;

                    Declarator d = fd.getDeclarator();
                    DirectDec dd = d != null ? d.getDirectDec() : null;
                    Identifier id = dd != null ? dd.getInner().getIdentifierToken() : null;
                    String name = id != null ? id.getName() : "<anon>";


                    if (!reachable.contains(name)) {
//                        System.out.println(name);

                        pruned.add(name);
                        return true;
                    }
                    return false;
                });

        if (!pruned.isEmpty()) {
        } else {
        }
    }

    private FunctionDefinition findOverload(String name, int actualArity) {
        List<FunctionDefinition> list = funcDefs.get(name);
        if (list == null) return null;
        for (FunctionDefinition f : list) {
            int declared = declaredParamCount.getOrDefault(f, 0);
            if (declared == actualArity) return f;
        }
        return null;
    }


    private final Map<String, List<FunctionDefinition>> funcDefs = new HashMap<>();
    private final Map<String, Set<String>> callGraph = new HashMap<>();
    private FunctionDefinition currentFunctionDef = null;
    private String currentFunctionName = null;

    public enum Kind { VARIABLE, FUNCTION, PARAMETER, TYPEDEF, ARRAY }

    public static final class SymbolInfo {
        public final String name;
        public final Kind   kind;
        public final int    line;
        public final Node   decl;
        public final Expr   sizeExpr;

        SymbolInfo(String n, Kind k, int ln, Node d) {
            name = n; kind = k; line = ln; decl = d;
            sizeExpr = null;
        }

        SymbolInfo(String n, Kind k, int ln, Node d, Expr size) {
            name = n; kind = k; line = ln; decl = d;
            sizeExpr = size;
        }

        @Override public String toString() {
            return kind + " " + name + " (line " + line + ")";
        }
    }

    private static final class Scope extends LinkedHashMap<String,SymbolInfo> {
        final int depth;
        Scope(int d){ depth = d; }
    }

    private final Deque<Scope> scopes = new ArrayDeque<>();
    public final List<String> errors = new ArrayList<>();

    public void analyze(Program p) {

        pushScope();

        TranslationUnit tu = p.getTranslationUnit();

        for (ExternalDeclaration ed : tu.getExternalDeclarations()) {

            FunctionDefinition fd = ed.getFunctionDefinition();
            if (fd != null) {
                Declarator  d  = fd.getDeclarator();
                DirectDec   dd = d  != null ? d.getDirectDec() : null;
                Identifier  id = null;

                if (dd != null) {
                    id = dd.getIdentifierToken();
                    if (id == null && dd.getInner() != null)
                        id = dd.getInner().getIdentifierToken();
                }
                if (id != null) {
                    declare(id.getName(), Kind.FUNCTION, id.getLine(), fd);
                    callGraph.putIfAbsent(id.getName(), new HashSet<>());
                }
                continue;
            }

            Declaration decl = ed.getDeclaration();
            if (decl == null) continue;

            DeclarationSpecifiers specs = decl.getSpecifiers();
            InitDeclaratorList    idl   = decl.getInitDecList();
            if (idl == null) continue;

            boolean hasTypedef = specs != null &&
                    "typedef".equals(specs.getSpecifiers()
                            .get(0).getRawType());
            boolean hasConst   = specs != null &&
                    "const".equals(specs.getSpecifiers()
                            .get(0).getRawType());

            for (InitDeclarator init : idl.getInitDeclarators()) {
                Declarator d  = init.getDeclarator();
                DirectDec  dd = d != null ? d.getDirectDec() : null;
                Identifier id = null;

                if (dd != null) {
                    id = dd.getIdentifierToken();
                    if (id == null && dd.getInner() != null)
                        id = dd.getInner().getIdentifierToken();
                }
                if (id == null) continue;

                Kind kind = Kind.VARIABLE;
                if (hasTypedef)        kind = Kind.TYPEDEF;
                else if (dd != null && dd.getExpr() != null) {
                    kind = Kind.ARRAY;
                    isArrayVar.put(id.getName(), true);
                }

                declare(id.getName(), kind, id.getLine(), init);
            }
        }

        p.accept(this);

        pruneUnreachable(p);

        popScope();
    }



    private void pushScope() { scopes.push(new Scope(scopes.size())); }
    private void popScope()  { scopes.pop(); }

    private void declare(String name, Kind kind, int line, Node declNode) {
        if (kind == Kind.VARIABLE || kind == Kind.PARAMETER || kind == Kind.ARRAY) {
            declaredButMaybeUnused.put(name, declNode);
        }

        if (scopes.isEmpty()) {
            pushScope();
        }
        Scope cur = scopes.peek();
        if (cur.containsKey(name)) {
        } else {
            if (kind == Kind.VARIABLE && isArrayVar.containsKey(name) && isArrayVar.get(name)) {
                Expr sizeExpr = null;
                if (declNode instanceof InitDeclarator) {
                    DirectDec dd = ((InitDeclarator)declNode).getDeclarator().getDirectDec();
                    sizeExpr = dd.getExpr();
                }

                cur.put(name, new SymbolInfo(name, Kind.ARRAY, line, declNode, sizeExpr));
            } else {
                cur.put(name, new SymbolInfo(name, kind, line, declNode));
            }
        }
    }

    private SymbolInfo lookup(String name) {
        for (Scope sc : scopes) {
            SymbolInfo si = sc.get(name);
            if (si != null) return si;
        }
        return null;
    }


    @Override public Void visit(Program p) {
        p.getTranslationUnit().accept(this);
        return null;
    }

    @Override public Void visit(TranslationUnit tu) {
        for (ExternalDeclaration ed : tu.getExternalDeclarations())
            ed.accept(this);
        return null;
    }

    @Override public Void visit(ExternalDeclaration ed) {
        if (ed.getDeclaration()        != null) ed.getDeclaration().accept(this);
        if (ed.getFunctionDefinition() != null) ed.getFunctionDefinition().accept(this);
        return null;
    }

    @Override
    public Void visit(FunctionDefinition fn) {

        Declarator decl = fn.getDeclarator();
        DirectDec dd    = decl != null ? decl.getDirectDec() : null;
        Identifier fnId = null;
        if (dd != null) {
            fnId = dd.getIdentifierToken();
            if (fnId == null && dd.getInner() != null)
                fnId = dd.getInner().getIdentifierToken();
        }
        currentFunctionName = fnId != null ? fnId.getName() : null;
        currentFunctionDef = fn;
        callGraph.putIfAbsent(currentFunctionName, new HashSet<>());

        int declared = 0;
        if (dd != null && dd.getParameterList() != null) {
            declared = dd.getParameterList().getParameters().size();
        }
        declaredParamCount.put(fn, declared);

        if (fnId != null) {
            declare(fnId.getName(), Kind.FUNCTION, fnId.getLine(), fn);
        }

        pushScope();
        if (dd != null && dd.getParameterList() != null) {
            for (ParameterDec pd : dd.getParameterList().getParameters()) {
                Identifier pId = pd.getIdentifierToken();
                if (pId != null) {
                    declare(pId.getName(), Kind.PARAMETER, pId.getLine(), pd);
                } else {
                    errors.add("Error: unnamed parameter in function '"
                            + (fnId != null ? fnId.getName() : "<anon>")
                            + "' at line " + pd.getLine());
                }
            }
        }

        Set<String> usedBefore = new HashSet<>(definitelyUsed);

        fn.getCompoundStmt().accept(this);

        Set<String> usedAfter = new HashSet<>(definitelyUsed);
        usedAfter.removeAll(usedBefore);

        if (dd != null && dd.getParameterList() != null) {
            ParameterList pl = dd.getParameterList();
            List<ParameterDec> all = pl.getParameters();
            List<ParameterDec> keep = new ArrayList<>();
            for (ParameterDec pd : all) {
                Identifier pId = pd.getIdentifierToken();
                if (pId == null || usedAfter.contains(pId.getName())) {
                    keep.add(pd);
                }
            }
            usefulParamCount.put(fn, keep.size());
            if (keep.size() != all.size()) {
                pl.setParameters(keep);
            }
        } else {
            usefulParamCount.put(fn, 0);
        }

        popScope();

        if (currentFunctionName != null) {
            funcDefs.computeIfAbsent(currentFunctionName, k -> new ArrayList<>()).add(fn);
        }
        currentFunctionDef = null;
        currentFunctionName = null;
        return null;
    }


    @Override 
    public Void visit(ParameterDec pd) {
        if (pd.getSpecs() != null) {
            pd.getSpecs().accept(this);
        }

        if (pd.getDeclarator() != null) {
            pd.getDeclarator().accept(this);

            DirectDec dd = pd.getDeclarator().getDirectDec();
            if (dd != null) {
                Identifier id = dd.getIdentifierToken();
                
                if (id == null && dd.getInner() != null) {
                    id = dd.getInner().getIdentifierToken();
                }
                
                if (id != null) {
                    pd.setIdentifierToken(id);
                }
            }
        }

        if (pd.getAbstractDec() != null) {
            pd.getAbstractDec().accept(this);
        }
        
        return null;
    }

    private Map<String, List<Assign>> assignmentsPerVar = new HashMap<>();
    private Map<String, Set<Integer>> variableUsageLines = new HashMap<>();



    private boolean isUsedInExpr(Expr expr, String varName) {
        if (expr == null) return false;

        if (expr instanceof Identifier) {
            return ((Identifier)expr).getName().equals(varName);
        }

        if (expr instanceof BinaryExpr) {
            BinaryExpr b = (BinaryExpr)expr;
            return isUsedInExpr(b.getLeft(),  varName)
                    || isUsedInExpr(b.getRight(), varName);
        }
        if (expr instanceof UnaryExpr) {
            return isUsedInExpr(((UnaryExpr)expr).getOperand(), varName);
        }
        if (expr instanceof CastExpr) {
            return isUsedInExpr(((CastExpr)expr).getExpr(), varName);
        }
        if (expr instanceof ExprCast) {
            return isUsedInExpr(((ExprCast)expr).getCastExpr(), varName);
        }
        if (expr instanceof CondExpr) {
            CondExpr c = (CondExpr)expr;
            return isUsedInExpr(c.getCondition(),   varName)
                    || isUsedInExpr(c.getThenExpr(),  varName)
                    || isUsedInExpr(c.getElseExpr(), varName);
        }
        if (expr instanceof CommaExpr) {
            CommaExpr c = (CommaExpr) expr;
            for (Expr sub : c.getExprs()) {
                if (isUsedInExpr(sub, varName)) {
                    return true;
                }
            }
            return false;
        }

        if (expr instanceof AssignExpr) {
            AssignExpr a = (AssignExpr)expr;
            return isUsedInExpr(a.getLeft(),  varName)
                    || isUsedInExpr(a.getRight(), varName);
        }
        if (expr instanceof FuncCallExpr) {
            FuncCallExpr f = (FuncCallExpr) expr;
            if (f.getName().equals(varName)) {
                return true;
            }
            for (Expr e : f.getArgs()) {
                if (isUsedInExpr(e, varName)) {
                    return true;
                }
            }
            return false;
        }

        if (expr instanceof FuncCall) {
            FuncCall fc = (FuncCall) expr;
            if (isUsedInExpr(fc.getFunction(), varName)) {
                return true;
            }
            ArgExpr args = fc.getArguments();
            if (args != null) {
                for (Expr e : args.getArgs()) {
                    if (isUsedInExpr(e, varName)) {
                        return true;
                    }
                }
            }
            return false;
        }

        if (expr instanceof FuncCallExpr) {
            FuncCallExpr f = (FuncCallExpr) expr;
            if (f.getName().equals(varName)) {
                return true;
            }
            for (Expr e : f.getArgs()) {
                if (isUsedInExpr(e, varName)) {
                    return true;
                }
            }
            return false;
        }
        

        return false;
    }

    @Override
    public Void visit(CompoundStmt cs) {
        pushScope();

        for (BlockItem bi : cs.getBlockItems()) {
            if (bi.getDeclaration() != null)
                bi.getDeclaration().accept(this);
            if (bi.getStmt()        != null)
                bi.getStmt().accept(this);
        }

        List<BlockItem> newItems = new ArrayList<>();
        boolean seenReturn = false;

        for (BlockItem bi : cs.getBlockItems()) {
            if (seenReturn) continue;

            Stmt s = bi.getStmt();


            if (bi.getDeclaration() != null) {
                InitDeclaratorList idl = bi.getDeclaration().getInitDecList();
                if (idl != null) {
                    boolean noneUsed = idl.getInitDeclarators().stream()
                            .map(init -> {
                                DirectDec dd = init.getDeclarator().getDirectDec();
                                Identifier id = dd.getIdentifierToken() != null
                                        ? dd.getIdentifierToken()
                                        : dd.getInner().getIdentifierToken();
                                return id.getName();
                            })
                            .noneMatch(definitelyUsed::contains);
                    if (noneUsed) {
                        continue;
                    }
                }
            }
            if (s instanceof ExprStmt) {
                Expr e = ((ExprStmt) s).getExpr();
                if ((e instanceof FuncCall && undeclaredCalls.contains(e))
                        || isPureExpression(e)) {
                    continue;
                }
            }
            newItems.add(bi);
            if (s instanceof ReturnStmt) seenReturn = true;
        }

        cs.setBlockItems(newItems);

        popScope();
        return null;
    }

    private void optimizeMultipleAssignments(CompoundStmt cs) {
        List<Stmt> stmtsToRemove = new ArrayList<>();

        for (Map.Entry<String, List<Assign>> entry : assignmentsPerVar.entrySet()) {
            String varName = entry.getKey();
            List<Assign> assignments = entry.getValue();

            if (assignments.size() < 2) continue;

            for (int i = 0; i < assignments.size() - 1; i++) {
                Assign current = assignments.get(i);
                int currentLine = current.getLine();
                int nextAssignLine = assignments.get(i + 1).getLine();

                Set<Integer> usageLines = variableUsageLines.getOrDefault(varName, Collections.emptySet());
                boolean usedBetweenAssignments = usageLines.stream()
                    .anyMatch(line -> line > currentLine && line < nextAssignLine);

                if (!usedBetweenAssignments) {
                    stmtsToRemove.add(current);
                }
            }
        }

        if (!stmtsToRemove.isEmpty()) {
            cs.getBlockItems().removeIf(bi -> {
                if (bi.getStmt() != null && stmtsToRemove.contains(bi.getStmt()))
                    return true;
                return false;
            });
        }
    }

    @Override public Void visit(Declaration decl) {

        DeclarationSpecifiers old = currentDeclSpecs;
        currentDeclSpecs = decl.getSpecifiers();

        if (decl.getInitDecList() != null)
            decl.getInitDecList().accept(this);
        if (decl.getSpecifiers() != null)
            decl.getSpecifiers().accept(this);

        currentDeclSpecs = old;

        return null;
    }


    @Override
    public Void visit(InitDeclaratorList idl) {
        for (InitDeclarator id : idl.getInitDeclarators()) {
            id.accept(this);
        }


        return null;
    }

    @Override
    public Void visit(InitDeclarator initDecl) {
        Declarator d = initDecl.getDeclarator();
        if (d == null || d.getDirectDec() == null) {
            return null;
        }

        DirectDec directDec = d.getDirectDec();
        Identifier id = directDec.getIdentifierToken();

        if (id == null && directDec.getInner() != null) {
            id = directDec.getInner().getIdentifierToken();
        }

        if (id == null) {

            if (initDecl.getInitializer() != null) {
                initDecl.getInitializer().accept(this);
            }
            return null;
        }

        String name = id.getName();
        int line = id.getLine();

        if (inTypedef) {
            if (currentDeclSpecs != null) {
                DeclarationSpecifiers ds = currentDeclSpecs;

                TypeSpecifier firstTs = ds.getSpecifiers().stream()
                        .map(DeclarationSpecifier::getTypeSpecifier)
                        .filter(Objects::nonNull)
                        .findFirst()
                        .orElse(null);

                if (firstTs != null) {
                    SpecifierQualifierList sq = new SpecifierQualifierList(firstTs);
                    TypeName aliased = new TypeName(sq);
                    typedefMap.put(name, aliased);

                }
            } else {
            }

            inTypedef = false;
        }
        else if (inConst) {
            Initializer init = initDecl.getInitializer();
            String valueText = "";
            if (init != null && init.getExpr() != null) {
                valueText = init.getExpr().toString();
            }

            constMap.put(name, valueText);

            inConst = false;
        }
        else {
            if (directDec.getExpr() != null) {
                Kind arrayKind = Kind.ARRAY;
                declare(name, arrayKind, line, initDecl);
                isArrayVar.put(name, true);
                definitelyUsed.add(name);
            } else {
                declare(name, Kind.VARIABLE, line, initDecl);
            }
        }


        if (directDec.getExpr() != null) {
            definitelyUsed.add(name);
        }

        if (initDecl.getInitializer() != null) {
            initDecl.getInitializer().accept(this);
        }

        return null;
    }


    @Override public Void visit(VarDec v) {
        declare(v.getName(), Kind.VARIABLE, v.getLine(), v);
        if (v.getInit() != null) v.getInit().accept(this);
        return null;
    }

    @Override public Void visit(BlockItem bi) {
        if (bi.getStmt()        != null) bi.getStmt().accept(this);
        if (bi.getDeclaration() != null) bi.getDeclaration().accept(this);
        return null;
    }

    @Override public Void visit(IfStmt i) {
        i.getCond().accept(this);

        pushScope();
        i.getThenBranch().accept(this);
        popScope();

        if (i.getElseBranch() != null) {
            pushScope();
            i.getElseBranch().accept(this);
            popScope();
        }
        return null;
    }

    @Override public Void visit(WhileStmt w) {
        w.getCond().accept(this);

        pushScope();
        w.getBody().accept(this);
        popScope();

        return null;
    }

    @Override public Void visit(ForStmt f) {
        pushScope();
        if (f.getInit()   != null) f.getInit().accept(this);
        if (f.getCond()   != null) f.getCond().accept(this);
        if (f.getUpdate() != null) f.getUpdate().accept(this);
        f.getBody().accept(this);
        popScope();
        return null;
    }

    @Override public Void visit(ReturnStmt r) {
        if (r.getExpr() != null) r.getExpr().accept(this);
        return null;
    }

    private static final Set<String> BUILTIN_FUNCTIONS = new HashSet<>(Arrays.asList(
        "printf", "scanf"
    ));

    @Override
    public Void visit(FuncCall fc) {
        ArgExpr args = fc.getArguments();

        if (args != null
                && args.getArgs().size() == 1
                && args.getArgs().get(0) instanceof CommaExpr) {
            CommaExpr comma = (CommaExpr) args.getArgs().get(0);
            args.setArgs(new ArrayList<>(comma.getExprs()));
        }

        fc.getFunction().accept(this);

        if (fc.getFunction() instanceof Identifier) {
            Identifier fnId = fc.getFunctionName();
            String     callee = fnId.getName();

            if (!BUILTIN_FUNCTIONS.contains(callee)) {

                SymbolInfo sym = lookup(callee);
                if (sym == null || sym.kind != Kind.FUNCTION) {
                    errors.add("Line:" + fnId.getLine()
                            + " -> function `" + callee + "` not declared");
                    undeclaredCalls.add(fc);
                } else {
                    fnId.setResolvedSymbol(sym);

                    if (currentFunctionName != null) {
                        callGraph.computeIfAbsent(currentFunctionName, k -> new HashSet<>())
                                .add(callee);
                    }

                    int actual = (args == null ? 0 : args.getArgs().size());

                    FunctionDefinition def = findOverload(callee, actual);

                    if (def == null) {

                        List<FunctionDefinition> overloads = funcDefs.get(callee);
                        int expected =
                                (overloads == null || overloads.isEmpty())
                                        ? 0
                                        : declaredParamCount.getOrDefault(overloads.get(0), 0);

                        errors.add("Line:" + fc.getLine()+"-> "
                                + callee + " not declared"
                                );

                    } else {

                        int keep = usefulParamCount.getOrDefault(def, actual);
                        if (args != null && args.getArgs().size() > keep) {
                            args.setArgs(new ArrayList<>(
                                    args.getArgs().subList(0, keep)
                            ));
                        }
                    }
                }
            }
        }

        if (args != null) {
            for (Expr e : args.getArgs()) e.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(FuncCallExpr fc) {

        for (Expr e : fc.getArgs()) {
            e.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(Identifier id) {
        String name = id.getName();

        if (BUILTIN_FUNCTIONS.contains(name)) {
            return null;
        }

        if (constMap.containsKey(name)) {
            String real = constMap.get(name);
            id.setName(real);
        }

        SymbolInfo sym = lookup(name);
        if (sym == null
                || (sym.kind != Kind.VARIABLE
                && sym.kind != Kind.PARAMETER
                && sym.kind != Kind.ARRAY && sym.kind != Kind.FUNCTION
        )) {
            errors.add("Line:" + id.getLine()
                    + "-> " + name
                    + " not declared");
        } else {
            id.setResolvedSymbol(sym);
            variableUsageLines
                    .computeIfAbsent(name, k -> new HashSet<>())
                    .add(id.getLine());
            definitelyUsed.add(name);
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

    @Override
    public Void visit(Constant c) {
        String raw = c.getValue();
        if (constMap.containsKey(raw)) {
            String real = constMap.get(raw);
            c.setValue(real);
        }
        return null;
    }

    @Override public Void visit(Literal  lit) { return null; }
    @Override public Void visit(Expr     node) { return null; }


    @Override
    public Void visit(DeclarationSpecifiers n) {
        DeclarationSpecifiers oldSpecs = currentDeclSpecs;
        currentDeclSpecs = n;

        String raw = n.getSpecifiers().get(0).getRawType();
        if ("typedef".equals(raw))      inTypedef = true;
        else if ("const".equals(raw))   inConst   = true;

        for (DeclarationSpecifier spec : n.getSpecifiers()) {
            spec.accept(this);
        }

        if (n.getSpecifiers().size() == 2) {
            DeclarationSpecifier nameSpec = n.getSpecifiers().get(1);
            TypeSpecifier ts = nameSpec.getTypeSpecifier();
            if (ts != null) {
                String varName = ts.getName();
                int    line    = ts.getLine();
                if (lookup(varName) == null) {
                    declare(varName, Kind.VARIABLE, line, nameSpec);
                }
            }
        }

        currentDeclSpecs = oldSpecs;
        return null;
    }


    @Override public Void visit(main.ast.nodes.declaration.Designation n) { return null; }
    @Override public Void visit(TypedefSpecifier n)  { return null; }
    @Override public Void visit(ConstSpecifier n)    { return null; }

    @Override public Void visit(Main n)                 { return null; }
    @Override public Void visit(FuncDec n)              {
    return null; }
    @Override public Void visit(DecList n)              { n.getDeclarations().forEach(d -> d.accept(this)); return null; }

    @Override public Void visit(IntType n)       { return null; }
    @Override public Void visit(BoolType n)      { return null; }
    @Override public Void visit(CharType n)      { return null; }
    @Override public Void visit(DoubleType n)    { return null; }
    @Override public Void visit(FloatType n)     { return null; }
    @Override public Void visit(ShortType n)     { return null; }
    @Override public Void visit(SignedType n)    { return null; }
    @Override public Void visit(StringType n)    { return null; }
    @Override public Void visit(UnsignedType n)  { return null; }
    @Override public Void visit(VoidType n)      { return null; }
    @Override public Void visit(LongType n)      { return null; }
    @Override public Void visit(AbstractDec n)   { return null; }

    @Override
    public Void visit(IdentifierType n) {
        String name = n.getName();
        if (typedefMap.containsKey(name)) {
            TypeName actual = typedefMap.get(name);
            n.setName(actual.getSpecifierList()
                    .getTypeSpecifier().getName());
        }
        return null;
    }

    @Override public Void visit(IntegerType n)      { return null; }
    @Override public Void visit(TIExpr n)      { return null; }
    @Override public Void visit(Designation n)      { return null; }

    @Override public Void visit(Stmt n)            { return null;
    }
    @Override public Void visit(FuncCallStmt n)    { n.getCall().accept(this); return null; }
    @Override
    public Void visit(Assign n) {
        String varName = n.getLeftHand();
        SymbolInfo sym = lookup(varName);
        if (sym == null) {
            errors.add(
                "Line:" + n.getLine()
                       + "-> " + varName
                       + " not declared"
            );
        } else if (sym.kind != Kind.VARIABLE && sym.kind != Kind.PARAMETER) {
        } else {
            definitelyUsed.add(varName);

            assignmentsPerVar.computeIfAbsent(varName, k -> new ArrayList<>()).add(n);
        }

        if (n.getRightHand() != null) {
            n.getRightHand().accept(this);
        }
        return null;
    }

    private boolean isPureExpression(Expr e) {
        if (e == null)                 return true;
        if (e instanceof Literal)      return true;
        if (e instanceof Constant)     return true;
        if (e instanceof Identifier)   return true;

        if (e instanceof UnaryExpr) {
            UnaryExpr u = (UnaryExpr) e;
            String op = u.getOperator().getOp();
            if ("++".equals(op) || "--".equals(op)) return false;
            return isPureExpression(u.getOperand());
        }

        if (e instanceof BinaryExpr) {
            BinaryExpr b = (BinaryExpr) e;
            return isPureExpression(b.getLeft()) &&
                   isPureExpression(b.getRight());
        }

        if (e instanceof CastExpr)
            return isPureExpression(((CastExpr) e).getExpr());

        if (e instanceof ExprCast)
            return isPureExpression(((ExprCast) e).getCastExpr());

        return false;
    }

    @Override
    public Void visit(BlockStmt n) {
        List<Stmt> kept = new ArrayList<>();
        boolean seenReturn = false;

        for (Stmt s : n.getStatements()) {
            if (seenReturn) {
                continue;
            }

            if (s instanceof FuncCallStmt) {
                FuncCallStmt funcCallStmt = (FuncCallStmt) s;
                FuncCallExpr funcCallExpr = funcCallStmt.getCall();
                if (undeclaredCalls.contains(funcCallExpr)) {
                    continue;
                }
            }
            if (s instanceof ExprStmt) {
                Expr e = ((ExprStmt) s).getExpr();
                if (e instanceof FuncCall && undeclaredCalls.contains(e)) {
                    continue;
                }
                if (isPureExpression(e)) {
                    continue;
                }
            }

            kept.add(s);
            if (s instanceof ReturnStmt) seenReturn = true;
        }

        n.setStatements(kept);

        for (Stmt s : kept) s.accept(this);
        return null;
    }

    @Override
    public Void visit(SelectionStmt n) {
        if (n.getCondition() != null) {
            n.getCondition().accept(this);
        }
        if (n.getThenStmt() != null) {
            n.getThenStmt().accept(this);
        }
        if (n.getElseStmt() != null) {
            n.getElseStmt().accept(this);
        }
        return null;
    }
    @Override
    public Void visit(IterStmt n) {
        switch (n.getType()) {
            case "while":
                pushScope();
                if (n.getExpr() != null) {
                    n.getExpr().accept(this);
                }
                if (n.getStmt() != null) {
                    n.getStmt().accept(this);
                }
                popScope();
                break;

            case "do":
                pushScope();
                if (n.getStmt() != null) {
                    n.getStmt().accept(this);
                }
                if (n.getExpr() != null) {
                    n.getExpr().accept(this);
                }
                popScope();
                break;

            case "for":
                pushScope();
                if (n.getForCondition() != null) {
                    n.getForCondition().accept(this);
                }
                if (n.getStmt() != null) {
                    n.getStmt().accept(this);
                }
                popScope();
                break;

            default:
                if (n.getExpr() != null) {
                    n.getExpr().accept(this);
                }
                if (n.getForCondition() != null) {
                    n.getForCondition().accept(this);
                }
                if (n.getStmt() != null) {
                    n.getStmt().accept(this);
                }
                break;
        }
        return null;
    }

    @Override
    public Void visit(ForCondition n) {
        if (n.getForDec() != null) {
            n.getForDec().accept(this);
        } else if (n.getExpr() != null) {
            n.getExpr().accept(this);
        }

        if (n.getFirstExpr() != null) {
            n.getFirstExpr().accept(this);
        }

        if (n.getSecondExpr() != null) {
            n.getSecondExpr().accept(this);
        }

        return null;
    }

    @Override
    public Void visit(ForDec n) {
        if (n.getDeclarationSpecifiers() != null) {
            n.getDeclarationSpecifiers().accept(this);
        }

        if (n.getInitDecList() != null) {
            n.getInitDecList().accept(this);
        }

        return null;
    }

    @Override
    public Void visit(ForExpr n) {
        if (n.getExpressions() != null) {
            for (Expr e : n.getExpressions()) {
                e.accept(this);
            }
        }
        return null;
    }

    @Override public Void visit(JumpStmt n)        { return null; }
    @Override public Void visit(BreakStmt n)       { return null; }
    @Override public Void visit(ContinueStmt n)    { return null; }
    @Override public Void visit(Return n)          {  return null; }
    @Override public Void visit(ExprStmt n)        { n.getExpr().accept(this); return null; }


    @Override public Void visit(Declarator n)               { if(n.getDirectDec()!=null) n.getDirectDec().accept(this); return null; }
    @Override public Void visit(DirectDec n)                {
        Identifier id = n.getIdentifierToken();
        if (id == null && n.getInner() != null) {
            id = n.getInner().getIdentifierToken();
        }

        if (id != null) {
            String name = id.getName();
            directDeclarations.put(name, n);

            if (n.getExpr() != null) {
                isArrayVar.put(name, true);
            }
        }

        return null;
    }
    @Override public Void visit(ArrayAbstractDeclarator n)  { return null; }
    @Override public Void visit(FunctionAbstractDeclarator n){ return null; }
    @Override public Void visit(ArrayDesignator n)          { return null; }
    @Override public Void visit(MemberDesignator n)         { return null; }
    @Override public Void visit(ArrayIndexExpr n)           { n.getArray().accept(this); n.getIndex().accept(this); return null; }

    @Override public Void visit(CastExpr n)     {  return null; }
    @Override public Void visit(PrefixExpr n)  {  return null; }
    @Override public Void visit(UnaryOperator n){ return null; }
    @Override public Void visit(ExprCast n)     {  return null; }
    @Override public Void visit(CondExpr n)    {  return null; }
    @Override public Void visit(ConditionalExpr n) {  return null; }
    @Override public Void visit(AssignExpr n)   {  return null; }
    @Override public Void visit(CommaExpr n)    {  return null; }

    @Override public Void visit(InitializerListExpr n) {  return null; }

    @Override
    public Void visit(ArrayIndexing n) {
        if (n.getArray() instanceof Identifier) {
            Identifier arrayId = (Identifier) n.getArray();
            String arrayName = arrayId.getName();
            int line = arrayId.getLine();

            if (lookup(arrayName) == null) {
                DirectDec decl = directDeclarations.get(arrayName);
                Node declNode  = (decl != null ? decl : n);
                declare(arrayName, Kind.ARRAY, line, declNode);
                isArrayVar.put(arrayName, true);
            }
        }

        n.getArray().accept(this);
        n.getIndex().accept(this);

        if (n.getArray() instanceof Identifier) {
            Identifier arrayId = (Identifier) n.getArray();
            String arrayName = arrayId.getName();
            int line = arrayId.getLine();

            definitelyUsed.add(arrayName);
            variableUsageLines
                    .computeIfAbsent(arrayName, k -> new HashSet<>())
                    .add(line);

        }

        return null;
    }



    @Override public Void visit(ArgExpr n) {
        n.getArgs().forEach(e -> e.accept(this));
        return null;
    }
    @Override public Void visit(ArgumentListExpr n) {  return null; }

    @Override public Void visit(AssignmentOp n) { return null; }

    @Override public Void visit(Initializer n)       { if(n.getExpr()!=null) n.getExpr().accept(this); if(n.getInitializerList()!=null) n.getInitializerList().accept(this); return null; }
    @Override public Void visit(InitializerList n)   {  return null; }

    @Override public Void visit(TypeName n) { return null; }

    public Map<FunctionDefinition, Integer> getUsefulParamCount() {
        return usefulParamCount;
    }

    public boolean isArrayVariable(String name) {
        return isArrayVar.containsKey(name) && isArrayVar.get(name);
    }

}

