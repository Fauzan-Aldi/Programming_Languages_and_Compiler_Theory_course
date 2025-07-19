package main.grammar;

    import main.ast.nodes.*;
    import main.ast.nodes.Stmt.*;
    import main.ast.nodes.expr.*;
    import main.ast.nodes.ExternalDeclaration.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.For.*;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface SimpleLangVisitor<T> extends ParseTreeVisitor<T> {
	T visitProgram(SimpleLangParser.ProgramContext ctx);
	T visitTranslationUnit(SimpleLangParser.TranslationUnitContext ctx);
	T visitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx);
	T visitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx);
	T visitDeclarationList(SimpleLangParser.DeclarationListContext ctx);
	T visitExpression(SimpleLangParser.ExpressionContext ctx);
	T visitArgumentExpressionList(SimpleLangParser.ArgumentExpressionListContext ctx);
	T visitUnaryOperator(SimpleLangParser.UnaryOperatorContext ctx);
	T visitCastExpression(SimpleLangParser.CastExpressionContext ctx);
	T visitAssignmentOperator(SimpleLangParser.AssignmentOperatorContext ctx);
	T visitDeclaration(SimpleLangParser.DeclarationContext ctx);
	T visitDeclarationSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx);
	T visitDeclarationSpecifier(SimpleLangParser.DeclarationSpecifierContext ctx);
	T visitInitDeclaratorList(SimpleLangParser.InitDeclaratorListContext ctx);
	T visitInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx);
	T visitTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx);
	T visitSpecifierQualifierList(SimpleLangParser.SpecifierQualifierListContext ctx);
	T visitDeclarator(SimpleLangParser.DeclaratorContext ctx);
	T visitDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx);
	T visitPointer(SimpleLangParser.PointerContext ctx);
	T visitParameterList(SimpleLangParser.ParameterListContext ctx);
	T visitParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx);
	T visitIdentifierList(SimpleLangParser.IdentifierListContext ctx);
	T visitTypeName(SimpleLangParser.TypeNameContext ctx);
	T visitAbstractDeclarator(SimpleLangParser.AbstractDeclaratorContext ctx);
	T visitDirectAbstractDeclarator(SimpleLangParser.DirectAbstractDeclaratorContext ctx);
	T visitInitializer(SimpleLangParser.InitializerContext ctx);
	T visitInitializerList(SimpleLangParser.InitializerListContext ctx);
	T visitDesignation(SimpleLangParser.DesignationContext ctx);
	T visitDesignator(SimpleLangParser.DesignatorContext ctx);
	T visitStatement(SimpleLangParser.StatementContext ctx);
	T visitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx);
	T visitBlockItem(SimpleLangParser.BlockItemContext ctx);
	T visitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx);
	T visitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx);
	T visitIterationStatement(SimpleLangParser.IterationStatementContext ctx);
	T visitForCondition(SimpleLangParser.ForConditionContext ctx);
	T visitForDeclaration(SimpleLangParser.ForDeclarationContext ctx);
	T visitForExpression(SimpleLangParser.ForExpressionContext ctx);
	T visitJumpStatement(SimpleLangParser.JumpStatementContext ctx);
}