package main.grammar;

    import main.ast.nodes.*;
    import main.ast.nodes.Stmt.*;
    import main.ast.nodes.expr.*;
    import main.ast.nodes.ExternalDeclaration.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.For.*;

import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

@SuppressWarnings("CheckReturnValue")
public class SimpleLangBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements SimpleLangVisitor<T> {
	@Override public T visitProgram(SimpleLangParser.ProgramContext ctx) { return visitChildren(ctx); }
	@Override public T visitTranslationUnit(SimpleLangParser.TranslationUnitContext ctx) { return visitChildren(ctx); }
	@Override public T visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) { return visitChildren(ctx); }
	@Override public T visitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) { return visitChildren(ctx); }
	@Override public T visitDeclarationList(SimpleLangParser.DeclarationListContext ctx) { return visitChildren(ctx); }
	@Override public T visitExpression(SimpleLangParser.ExpressionContext ctx) { return visitChildren(ctx); }
	@Override public T visitArgumentExpressionList(SimpleLangParser.ArgumentExpressionListContext ctx) { return visitChildren(ctx); }
	@Override public T visitUnaryOperator(SimpleLangParser.UnaryOperatorContext ctx) { return visitChildren(ctx); }
	@Override public T visitCastExpression(SimpleLangParser.CastExpressionContext ctx) { return visitChildren(ctx); }
	@Override public T visitAssignmentOperator(SimpleLangParser.AssignmentOperatorContext ctx) { return visitChildren(ctx); }
	@Override public T visitDeclaration(SimpleLangParser.DeclarationContext ctx) { return visitChildren(ctx); }
	@Override public T visitDeclarationSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx) { return visitChildren(ctx); }
	@Override public T visitDeclarationSpecifier(SimpleLangParser.DeclarationSpecifierContext ctx) { return visitChildren(ctx); }
	@Override public T visitInitDeclaratorList(SimpleLangParser.InitDeclaratorListContext ctx) { return visitChildren(ctx); }
	@Override public T visitInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx) { return visitChildren(ctx); }
	@Override public T visitTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) { return visitChildren(ctx); }
	@Override public T visitSpecifierQualifierList(SimpleLangParser.SpecifierQualifierListContext ctx) { return visitChildren(ctx); }
	@Override public T visitDeclarator(SimpleLangParser.DeclaratorContext ctx) { return visitChildren(ctx); }
	@Override public T visitDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx) { return visitChildren(ctx); }
	@Override public T visitPointer(SimpleLangParser.PointerContext ctx) { return visitChildren(ctx); }
	@Override public T visitParameterList(SimpleLangParser.ParameterListContext ctx) { return visitChildren(ctx); }
	@Override public T visitParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx) { return visitChildren(ctx); }
	@Override public T visitIdentifierList(SimpleLangParser.IdentifierListContext ctx) { return visitChildren(ctx); }
	@Override public T visitTypeName(SimpleLangParser.TypeNameContext ctx) { return visitChildren(ctx); }
	@Override public T visitAbstractDeclarator(SimpleLangParser.AbstractDeclaratorContext ctx) { return visitChildren(ctx); }
	@Override public T visitDirectAbstractDeclarator(SimpleLangParser.DirectAbstractDeclaratorContext ctx) { return visitChildren(ctx); }
	@Override public T visitInitializer(SimpleLangParser.InitializerContext ctx) { return visitChildren(ctx); }
	@Override public T visitInitializerList(SimpleLangParser.InitializerListContext ctx) { return visitChildren(ctx); }
	@Override public T visitDesignation(SimpleLangParser.DesignationContext ctx) { return visitChildren(ctx); }
	@Override public T visitDesignator(SimpleLangParser.DesignatorContext ctx) { return visitChildren(ctx); }
	@Override public T visitStatement(SimpleLangParser.StatementContext ctx) { return visitChildren(ctx); }
	@Override public T visitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) { return visitChildren(ctx); }
	@Override public T visitBlockItem(SimpleLangParser.BlockItemContext ctx) { return visitChildren(ctx); }
	@Override public T visitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) { return visitChildren(ctx); }
	@Override public T visitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) { return visitChildren(ctx); }
	@Override public T visitIterationStatement(SimpleLangParser.IterationStatementContext ctx) { return visitChildren(ctx); }
	@Override public T visitForCondition(SimpleLangParser.ForConditionContext ctx) { return visitChildren(ctx); }
	@Override public T visitForDeclaration(SimpleLangParser.ForDeclarationContext ctx) { return visitChildren(ctx); }
	@Override public T visitForExpression(SimpleLangParser.ForExpressionContext ctx) { return visitChildren(ctx); }
	@Override public T visitJumpStatement(SimpleLangParser.JumpStatementContext ctx) { return visitChildren(ctx); }
}