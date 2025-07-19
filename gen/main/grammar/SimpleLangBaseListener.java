package main.grammar;

    import main.ast.nodes.*;
    import main.ast.nodes.Stmt.*;
    import main.ast.nodes.expr.*;
    import main.ast.nodes.ExternalDeclaration.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.For.*;


import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

@SuppressWarnings("CheckReturnValue")
public class SimpleLangBaseListener implements SimpleLangListener {
	@Override public void enterProgram(SimpleLangParser.ProgramContext ctx) { }
	@Override public void exitProgram(SimpleLangParser.ProgramContext ctx) { }
	@Override public void enterTranslationUnit(SimpleLangParser.TranslationUnitContext ctx) { }
	@Override public void exitTranslationUnit(SimpleLangParser.TranslationUnitContext ctx) { }
	@Override public void enterExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) { }
	@Override public void exitExternalDeclaration(SimpleLangParser.ExternalDeclarationContext ctx) { }
	@Override public void enterFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) { }
	@Override public void exitFunctionDefinition(SimpleLangParser.FunctionDefinitionContext ctx) { }
	@Override public void enterDeclarationList(SimpleLangParser.DeclarationListContext ctx) { }
	@Override public void exitDeclarationList(SimpleLangParser.DeclarationListContext ctx) { }
	@Override public void enterExpression(SimpleLangParser.ExpressionContext ctx) { }
	@Override public void exitExpression(SimpleLangParser.ExpressionContext ctx) { }
	@Override public void enterArgumentExpressionList(SimpleLangParser.ArgumentExpressionListContext ctx) { }
	@Override public void exitArgumentExpressionList(SimpleLangParser.ArgumentExpressionListContext ctx) { }
	@Override public void enterUnaryOperator(SimpleLangParser.UnaryOperatorContext ctx) { }
	@Override public void exitUnaryOperator(SimpleLangParser.UnaryOperatorContext ctx) { }
	@Override public void enterCastExpression(SimpleLangParser.CastExpressionContext ctx) { }
	@Override public void exitCastExpression(SimpleLangParser.CastExpressionContext ctx) { }
	@Override public void enterAssignmentOperator(SimpleLangParser.AssignmentOperatorContext ctx) { }
	@Override public void exitAssignmentOperator(SimpleLangParser.AssignmentOperatorContext ctx) { }
	@Override public void enterDeclaration(SimpleLangParser.DeclarationContext ctx) { }
	@Override public void exitDeclaration(SimpleLangParser.DeclarationContext ctx) { }
	@Override public void enterDeclarationSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx) { }
	@Override public void exitDeclarationSpecifiers(SimpleLangParser.DeclarationSpecifiersContext ctx) { }
	@Override public void enterDeclarationSpecifier(SimpleLangParser.DeclarationSpecifierContext ctx) { }
	@Override public void exitDeclarationSpecifier(SimpleLangParser.DeclarationSpecifierContext ctx) { }
	@Override public void enterInitDeclaratorList(SimpleLangParser.InitDeclaratorListContext ctx) { }
	@Override public void exitInitDeclaratorList(SimpleLangParser.InitDeclaratorListContext ctx) { }
	@Override public void enterInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx) { }
	@Override public void exitInitDeclarator(SimpleLangParser.InitDeclaratorContext ctx) { }
	@Override public void enterTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) { }
	@Override public void exitTypeSpecifier(SimpleLangParser.TypeSpecifierContext ctx) { }
	@Override public void enterSpecifierQualifierList(SimpleLangParser.SpecifierQualifierListContext ctx) { }
	@Override public void exitSpecifierQualifierList(SimpleLangParser.SpecifierQualifierListContext ctx) { }
	@Override public void enterDeclarator(SimpleLangParser.DeclaratorContext ctx) { }
	@Override public void exitDeclarator(SimpleLangParser.DeclaratorContext ctx) { }
	@Override public void enterDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx) { }
	@Override public void exitDirectDeclarator(SimpleLangParser.DirectDeclaratorContext ctx) { }
	@Override public void enterPointer(SimpleLangParser.PointerContext ctx) { }
	@Override public void exitPointer(SimpleLangParser.PointerContext ctx) { }
	@Override public void enterParameterList(SimpleLangParser.ParameterListContext ctx) { }
	@Override public void exitParameterList(SimpleLangParser.ParameterListContext ctx) { }
	@Override public void enterParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx) { }
	@Override public void exitParameterDeclaration(SimpleLangParser.ParameterDeclarationContext ctx) { }
	@Override public void enterIdentifierList(SimpleLangParser.IdentifierListContext ctx) { }
	@Override public void exitIdentifierList(SimpleLangParser.IdentifierListContext ctx) { }
	@Override public void enterTypeName(SimpleLangParser.TypeNameContext ctx) { }
	@Override public void exitTypeName(SimpleLangParser.TypeNameContext ctx) { }
	@Override public void enterAbstractDeclarator(SimpleLangParser.AbstractDeclaratorContext ctx) { }
	@Override public void exitAbstractDeclarator(SimpleLangParser.AbstractDeclaratorContext ctx) { }
	@Override public void enterDirectAbstractDeclarator(SimpleLangParser.DirectAbstractDeclaratorContext ctx) { }
	@Override public void exitDirectAbstractDeclarator(SimpleLangParser.DirectAbstractDeclaratorContext ctx) { }
	@Override public void enterInitializer(SimpleLangParser.InitializerContext ctx) { }
	@Override public void exitInitializer(SimpleLangParser.InitializerContext ctx) { }
	@Override public void enterInitializerList(SimpleLangParser.InitializerListContext ctx) { }
	@Override public void exitInitializerList(SimpleLangParser.InitializerListContext ctx) { }
	@Override public void enterDesignation(SimpleLangParser.DesignationContext ctx) { }
	@Override public void exitDesignation(SimpleLangParser.DesignationContext ctx) { }
	@Override public void enterDesignator(SimpleLangParser.DesignatorContext ctx) { }
	@Override public void exitDesignator(SimpleLangParser.DesignatorContext ctx) { }
	@Override public void enterStatement(SimpleLangParser.StatementContext ctx) { }
	@Override public void exitStatement(SimpleLangParser.StatementContext ctx) { }
	@Override public void enterCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) { }
	@Override public void exitCompoundStatement(SimpleLangParser.CompoundStatementContext ctx) { }
	@Override public void enterBlockItem(SimpleLangParser.BlockItemContext ctx) { }
	@Override public void exitBlockItem(SimpleLangParser.BlockItemContext ctx) { }
	@Override public void enterExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) { }
	@Override public void exitExpressionStatement(SimpleLangParser.ExpressionStatementContext ctx) { }
	@Override public void enterSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) { }
	@Override public void exitSelectionStatement(SimpleLangParser.SelectionStatementContext ctx) { }
	@Override public void enterIterationStatement(SimpleLangParser.IterationStatementContext ctx) { }
	@Override public void exitIterationStatement(SimpleLangParser.IterationStatementContext ctx) { }
	@Override public void enterForCondition(SimpleLangParser.ForConditionContext ctx) { }
	@Override public void exitForCondition(SimpleLangParser.ForConditionContext ctx) { }
	@Override public void enterForDeclaration(SimpleLangParser.ForDeclarationContext ctx) { }
	@Override public void exitForDeclaration(SimpleLangParser.ForDeclarationContext ctx) { }
	@Override public void enterForExpression(SimpleLangParser.ForExpressionContext ctx) { }
	@Override public void exitForExpression(SimpleLangParser.ForExpressionContext ctx) { }
	@Override public void enterJumpStatement(SimpleLangParser.JumpStatementContext ctx) { }
	@Override public void exitJumpStatement(SimpleLangParser.JumpStatementContext ctx) { }

	@Override public void enterEveryRule(ParserRuleContext ctx) { }
	@Override public void exitEveryRule(ParserRuleContext ctx) { }
	@Override public void visitTerminal(TerminalNode node) { }
	@Override public void visitErrorNode(ErrorNode node) { }
}