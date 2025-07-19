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
import main.ast.nodes.declaration.designator.Designation;
import main.ast.nodes.expr.CastExpr;
import main.ast.nodes.declaration.FuncDec;
import main.ast.nodes.declaration.Main;
import main.ast.nodes.expr.*;
import main.ast.nodes.expr.ArgumentListExpr;
import main.ast.nodes.declaration.*;
import main.ast.nodes.declaration.designator.*;
import main.ast.nodes.type.*;

public interface IVisitor<T> {

    T visit(Program program);
    T visit(DeclarationSpecifiers program);
    T visit(DeclarationSpecifier program);

    T visit(Stmt program);
    T visit(main.ast.nodes.declaration.Designation program);

    T visit(Main main);
    T visit(IfStmt ifStmt);
    T visit(FuncCallStmt funcCall);
    T visit(Assign assign);
    T visit(FuncDec funcDec);
    T visit(UnaryExpr unaryExpr);
    T visit(BinaryExpr binaryExpr);
    T visit(Identifier identifier);
    T visit(InitDeclaratorList identifier);

    T visit(IntType int_Val);
    T visit(BoolType bool_Val);
    T visit(CharType char_Val);
    T visit(DoubleType double_Val);
    T visit(FloatType float_Val);
    T visit(ShortType short_Val);
    T visit(SignedType signed_Val);
    T visit(StringType string_Val);
    T visit(UnsignedType unsigned_Val);
    T visit(VoidType void_Val);

    T visit(FuncCallExpr func_call_expr);
    T visit(Return returnStmt);

    T visit(main.ast.nodes.declaration.VarDec node);
    T visit(BlockStmt node);
    T visit(ForStmt node);
    T visit(WhileStmt node);
    T visit(ReturnStmt node);
    T visit(ExprStmt node);
    T visit(Literal node);
    T visit(ArgumentListExpr argumentListExpr);
    T visit(CastExpr castExpr);
    T visit(BreakStmt breakStmt);
    T visit(ContinueStmt continueStmt);
    T visit(InitializerListExpr initializerListExpr);
    T visit(TypedefSpecifier n);
    T visit(ConstSpecifier n);
    T visit(ArrayAbstractDeclarator n);
    T visit(FunctionAbstractDeclarator n);
    T visit(ArrayDesignator n);
    T visit(MemberDesignator n);
    T visit(IdentifierType identifierType);
    T visit(ArrayIndexExpr arrayIndexExpr);
    T visit(CommaExpr commaExpr);
    T visit(AssignExpr assignExpr);
    T visit(LongType long_Val);
    T visit(IntegerType int_Val);
    T visit(ConditionalExpr conditionalExpr);

    T visit(CompoundStmt stmt);
    T visit(BlockItem item);
    T visit(SelectionStmt stmt);
    T visit(IterStmt stmt);
    T visit(JumpStmt stmt);

    T visit(Expr expr);
    T visit(Constant constant);
    T visit(TIExpr tiExpr);
    T visit(ArrayIndexing arrayIndexing);
    T visit(FuncCall funcCall);
    T visit(PrefixExpr prefixExpr);
    T visit(UnaryOperator unaryOperator);
    T visit(ExprCast exprCast);
    T visit(CondExpr condExpr);
    T visit(ArgExpr argExpr);
    T visit(AssignmentOp assignmentOp);

    T visit(ForCondition condition);
    T visit(ForDec forDec);
    T visit(ForExpr forExpr);
    T visit(FunctionDefinition forExpr);
    T visit(ExternalDeclaration forExpr);

    T visit(DecList forExpr);
    T visit(TranslationUnit forExpr);
    T visit(Declarator forExpr);
    T visit(Declaration forExpr);
    T visit(Designation forExpr);
    T visit(TypeName forExpr);
    T visit(InitializerList forExpr);
    T visit(DirectDec forExpr);
    T visit(ParameterDec forExpr);
    T visit(Initializer forExpr);
    T visit(InitDeclarator forExpr);
    T visit(TypeSpecifier forExpr);
    T visit(SpecifierQualifierList forExpr);
    T visit(AbstractDec forExpr);


}
