package main.grammar;

    import main.ast.nodes.*;
    import main.ast.nodes.Stmt.*;
    import main.ast.nodes.expr.*;
    import main.ast.nodes.ExternalDeclaration.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.For.*;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SimpleLangParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, Break=2, Char=3, Const=4, Continue=5, End=6, Do=7, Double=8, Else=9, 
		Float=10, For=11, If=12, Int=13, Long=14, Return=15, Short=16, Signed=17, 
		Sizeof=18, Switch=19, Typedef=20, Unsigned=21, Void=22, While=23, Bool=24, 
		LeftParen=25, RightParen=26, LeftBracket=27, RightBracket=28, LeftBrace=29, 
		RightBrace=30, Less=31, LessEqual=32, Greater=33, GreaterEqual=34, LeftShift=35, 
		RightShift=36, Plus=37, PlusPlus=38, Minus=39, MinusMinus=40, Star=41, 
		Div=42, Mod=43, And=44, Or=45, AndAnd=46, OrOr=47, Xor=48, Not=49, Tilde=50, 
		Question=51, Colon=52, Semi=53, Comma=54, Assign=55, StarAssign=56, DivAssign=57, 
		ModAssign=58, PlusAssign=59, MinusAssign=60, LeftShiftAssign=61, RightShiftAssign=62, 
		AndAssign=63, XorAssign=64, OrAssign=65, Equal=66, NotEqual=67, Arrow=68, 
		Dot=69, Identifier=70, TAB=71, Constant=72, DigitSequence=73, StringLiteral=74, 
		MultiLineMacro=75, Directive=76, Whitespace=77, Newline=78, BlockComment=79, 
		LineComment=80, INDENT_SPACE=81, INDENT_TAB=82, Indent=83;
	public static final int
		RULE_program = 0, RULE_translationUnit = 1, RULE_externalDeclaration = 2, 
		RULE_functionDefinition = 3, RULE_declarationList = 4, RULE_expression = 5, 
		RULE_argumentExpressionList = 6, RULE_unaryOperator = 7, RULE_castExpression = 8, 
		RULE_assignmentOperator = 9, RULE_declaration = 10, RULE_declarationSpecifiers = 11, 
		RULE_declarationSpecifier = 12, RULE_initDeclaratorList = 13, RULE_initDeclarator = 14, 
		RULE_typeSpecifier = 15, RULE_specifierQualifierList = 16, RULE_declarator = 17, 
		RULE_directDeclarator = 18, RULE_pointer = 19, RULE_parameterList = 20, 
		RULE_parameterDeclaration = 21, RULE_identifierList = 22, RULE_typeName = 23, 
		RULE_abstractDeclarator = 24, RULE_directAbstractDeclarator = 25, RULE_initializer = 26, 
		RULE_initializerList = 27, RULE_designation = 28, RULE_designator = 29, 
		RULE_statement = 30, RULE_compoundStatement = 31, RULE_blockItem = 32, 
		RULE_expressionStatement = 33, RULE_selectionStatement = 34, RULE_iterationStatement = 35, 
		RULE_forCondition = 36, RULE_forDeclaration = 37, RULE_forExpression = 38, 
		RULE_jumpStatement = 39;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "translationUnit", "externalDeclaration", "functionDefinition", 
			"declarationList", "expression", "argumentExpressionList", "unaryOperator", 
			"castExpression", "assignmentOperator", "declaration", "declarationSpecifiers", 
			"declarationSpecifier", "initDeclaratorList", "initDeclarator", "typeSpecifier", 
			"specifierQualifierList", "declarator", "directDeclarator", "pointer", 
			"parameterList", "parameterDeclaration", "identifierList", "typeName", 
			"abstractDeclarator", "directAbstractDeclarator", "initializer", "initializerList", 
			"designation", "designator", "statement", "compoundStatement", "blockItem", 
			"expressionStatement", "selectionStatement", "iterationStatement", "forCondition", 
			"forDeclaration", "forExpression", "jumpStatement"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'/t'", "'break'", "'char'", "'const'", "'continue'", "'end'", 
			"'do'", "'double'", "'else'", "'float'", "'for'", "'if'", "'int'", "'long'", 
			"'return'", "'short'", "'signed'", "'sizeof'", "'switch'", "'typedef'", 
			"'unsigned'", "'void'", "'while'", "'bool'", "'('", "')'", "'['", "']'", 
			"'{'", "'}'", "'<'", "'<='", "'>'", "'>='", "'<<'", "'>>'", "'+'", "'++'", 
			"'-'", "'--'", "'*'", "'/'", "'%'", "'&'", "'|'", "'&&'", "'||'", "'^'", 
			"'!'", "'~'", "'?'", "':'", "';'", "','", "'='", "'*='", "'/='", "'%='", 
			"'+='", "'-='", "'<<='", "'>>='", "'&='", "'^='", "'|='", "'=='", "'!='", 
			"'->'", "'.'", null, null, null, null, null, null, null, null, null, 
			null, null, "'    '", "'\\t'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, "Break", "Char", "Const", "Continue", "End", "Do", "Double", 
			"Else", "Float", "For", "If", "Int", "Long", "Return", "Short", "Signed", 
			"Sizeof", "Switch", "Typedef", "Unsigned", "Void", "While", "Bool", "LeftParen", 
			"RightParen", "LeftBracket", "RightBracket", "LeftBrace", "RightBrace", 
			"Less", "LessEqual", "Greater", "GreaterEqual", "LeftShift", "RightShift", 
			"Plus", "PlusPlus", "Minus", "MinusMinus", "Star", "Div", "Mod", "And", 
			"Or", "AndAnd", "OrOr", "Xor", "Not", "Tilde", "Question", "Colon", "Semi", 
			"Comma", "Assign", "StarAssign", "DivAssign", "ModAssign", "PlusAssign", 
			"MinusAssign", "LeftShiftAssign", "RightShiftAssign", "AndAssign", "XorAssign", 
			"OrAssign", "Equal", "NotEqual", "Arrow", "Dot", "Identifier", "TAB", 
			"Constant", "DigitSequence", "StringLiteral", "MultiLineMacro", "Directive", 
			"Whitespace", "Newline", "BlockComment", "LineComment", "INDENT_SPACE", 
			"INDENT_TAB", "Indent"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "SimpleLang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SimpleLangParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Program programRet;
		public TranslationUnitContext id;
		public TerminalNode EOF() { return getToken(SimpleLangParser.EOF, 0); }
		public TranslationUnitContext translationUnit() {
			return getRuleContext(TranslationUnitContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ProgramContext)_localctx).programRet =  new Program();
			setState(84);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9009398335890714L) != 0) || ((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 10497L) != 0)) {
				{
				setState(81);
				((ProgramContext)_localctx).id = translationUnit();
				_localctx.programRet.setTranslationUnit(((ProgramContext)_localctx).id.translationUnitRet);
				}
			}

			setState(86);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TranslationUnitContext extends ParserRuleContext {
		public TranslationUnit translationUnitRet;
		public ExternalDeclarationContext id;
		public List<ExternalDeclarationContext> externalDeclaration() {
			return getRuleContexts(ExternalDeclarationContext.class);
		}
		public ExternalDeclarationContext externalDeclaration(int i) {
			return getRuleContext(ExternalDeclarationContext.class,i);
		}
		public TranslationUnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_translationUnit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTranslationUnit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTranslationUnit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTranslationUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TranslationUnitContext translationUnit() throws RecognitionException {
		TranslationUnitContext _localctx = new TranslationUnitContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_translationUnit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((TranslationUnitContext)_localctx).translationUnitRet =  new TranslationUnit();
			setState(92); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(89);
				((TranslationUnitContext)_localctx).id = externalDeclaration();
				_localctx.translationUnitRet.addExternalDeclaration(((TranslationUnitContext)_localctx).id.externalDeclarationRet);
				}
				}
				setState(94); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 9009398335890714L) != 0) || ((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 10497L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExternalDeclarationContext extends ParserRuleContext {
		public ExternalDeclaration externalDeclarationRet;
		public FunctionDefinitionContext a;
		public DeclarationContext b;
		public FunctionDefinitionContext functionDefinition() {
			return getRuleContext(FunctionDefinitionContext.class,0);
		}
		public List<TerminalNode> INDENT_SPACE() { return getTokens(SimpleLangParser.INDENT_SPACE); }
		public TerminalNode INDENT_SPACE(int i) {
			return getToken(SimpleLangParser.INDENT_SPACE, i);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public TerminalNode Semi() { return getToken(SimpleLangParser.Semi, 0); }
		public ExternalDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_externalDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExternalDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExternalDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExternalDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExternalDeclarationContext externalDeclaration() throws RecognitionException {
		ExternalDeclarationContext _localctx = new ExternalDeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_externalDeclaration);
		int _la;
		try {
			int _alt;
			setState(128);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(99);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__0 || _la==Newline || _la==INDENT_SPACE) {
					{
					{
					setState(96);
					_la = _input.LA(1);
					if ( !(_la==T__0 || _la==Newline || _la==INDENT_SPACE) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					setState(101);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(102);
				((ExternalDeclarationContext)_localctx).a = functionDefinition();
				setState(106);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(103);
						_la = _input.LA(1);
						if ( !(_la==T__0 || _la==Newline || _la==INDENT_SPACE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						} 
					}
					setState(108);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				}

				            ((ExternalDeclarationContext)_localctx).externalDeclarationRet =  new ExternalDeclaration();
				            _localctx.externalDeclarationRet.setFunctionDefinition(((ExternalDeclarationContext)_localctx).a.functionDefinitionRet);
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(114);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(111);
						_la = _input.LA(1);
						if ( !(_la==T__0 || _la==Newline || _la==INDENT_SPACE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						} 
					}
					setState(116);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
				}
				setState(117);
				((ExternalDeclarationContext)_localctx).b = declaration();
				setState(121);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(118);
						_la = _input.LA(1);
						if ( !(_la==T__0 || _la==Newline || _la==INDENT_SPACE) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						} 
					}
					setState(123);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
				}

				            ((ExternalDeclarationContext)_localctx).externalDeclarationRet =  new ExternalDeclaration();
				            _localctx.externalDeclarationRet.setDeclaration(((ExternalDeclarationContext)_localctx).b.declarationRet);
				            _localctx.externalDeclarationRet.setLine(((ExternalDeclarationContext)_localctx).b.declarationRet.getLine());
				        
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				((ExternalDeclarationContext)_localctx).externalDeclarationRet =  new ExternalDeclaration();
				setState(127);
				match(Semi);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDefinitionContext extends ParserRuleContext {
		public FunctionDefinition functionDefinitionRet;
		public DeclarationSpecifiersContext ds;
		public DeclaratorContext d;
		public DeclarationListContext dl;
		public CompoundStatementContext c;
		public TerminalNode End() { return getToken(SimpleLangParser.End, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public CompoundStatementContext compoundStatement() {
			return getRuleContext(CompoundStatementContext.class,0);
		}
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public DeclarationListContext declarationList() {
			return getRuleContext(DeclarationListContext.class,0);
		}
		public List<TerminalNode> Indent() { return getTokens(SimpleLangParser.Indent); }
		public TerminalNode Indent(int i) {
			return getToken(SimpleLangParser.Indent, i);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public FunctionDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterFunctionDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitFunctionDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitFunctionDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDefinitionContext functionDefinition() throws RecognitionException {
		FunctionDefinitionContext _localctx = new FunctionDefinitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_functionDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((FunctionDefinitionContext)_localctx).functionDefinitionRet =  new FunctionDefinition(); 
			setState(134);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(131);
				((FunctionDefinitionContext)_localctx).ds = declarationSpecifiers();
				 _localctx.functionDefinitionRet.setDecSpecifiers(((FunctionDefinitionContext)_localctx).ds.declarationSpecifiersRet); 
				}
				break;
			}
			setState(136);
			((FunctionDefinitionContext)_localctx).d = declarator();

			        _localctx.functionDefinitionRet.setDeclarator(((FunctionDefinitionContext)_localctx).d.declaratorRet);
			        _localctx.functionDefinitionRet.setLine(((FunctionDefinitionContext)_localctx).d.declaratorRet.getLine());
			      
			setState(141);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				{
				setState(138);
				((FunctionDefinitionContext)_localctx).dl = declarationList();
				 _localctx.functionDefinitionRet.setDecList(((FunctionDefinitionContext)_localctx).dl.decListRet); 
				}
				break;
			}
			setState(146);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline || _la==Indent) {
				{
				{
				setState(143);
				_la = _input.LA(1);
				if ( !(_la==Newline || _la==Indent) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(148);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(149);
			((FunctionDefinitionContext)_localctx).c = compoundStatement();
			 _localctx.functionDefinitionRet.setCompoundStmt(((FunctionDefinitionContext)_localctx).c.compoundStmtRet); 
			setState(151);
			match(End);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationListContext extends ParserRuleContext {
		public DecList decListRet;
		public DeclarationContext first;
		public DeclarationContext d;
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public DeclarationListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationListContext declarationList() throws RecognitionException {
		DeclarationListContext _localctx = new DeclarationListContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_declarationList);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			 ((DeclarationListContext)_localctx).decListRet =  new DecList(); 
			setState(154);
			((DeclarationListContext)_localctx).first = declaration();

			       _localctx.decListRet.addDeclaration(((DeclarationListContext)_localctx).first.declarationRet);
			       _localctx.decListRet.setLine(((DeclarationListContext)_localctx).first.declarationRet.getLine());
			     
			setState(161);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(156);
					((DeclarationListContext)_localctx).d = declaration();

					         _localctx.decListRet.addDeclaration(((DeclarationListContext)_localctx).d.declarationRet);
					       
					}
					} 
				}
				setState(163);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Expr exprRet;
		public ExpressionContext e1;
		public ExpressionContext fe;
		public ExpressionContext ue;
		public ExpressionContext ue2;
		public Token id;
		public Token c;
		public Token str;
		public ExpressionContext e;
		public TypeNameContext t;
		public InitializerListContext i;
		public Token pp;
		public Token mm;
		public Token s;
		public UnaryOperatorContext u;
		public CastExpressionContext c1;
		public TypeNameContext t1;
		public CastExpressionContext ce;
		public Token op;
		public ExpressionContext e2;
		public Token q;
		public ExpressionContext e3;
		public AssignmentOperatorContext a;
		public Token lp;
		public ArgumentExpressionListContext fa;
		public Token rp;
		public Token lp2;
		public Token rp2;
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TerminalNode Constant() { return getToken(SimpleLangParser.Constant, 0); }
		public List<TerminalNode> StringLiteral() { return getTokens(SimpleLangParser.StringLiteral); }
		public TerminalNode StringLiteral(int i) {
			return getToken(SimpleLangParser.StringLiteral, i);
		}
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode LeftBrace() { return getToken(SimpleLangParser.LeftBrace, 0); }
		public TerminalNode RightBrace() { return getToken(SimpleLangParser.RightBrace, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public InitializerListContext initializerList() {
			return getRuleContext(InitializerListContext.class,0);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public List<TerminalNode> Sizeof() { return getTokens(SimpleLangParser.Sizeof); }
		public TerminalNode Sizeof(int i) {
			return getToken(SimpleLangParser.Sizeof, i);
		}
		public UnaryOperatorContext unaryOperator() {
			return getRuleContext(UnaryOperatorContext.class,0);
		}
		public CastExpressionContext castExpression() {
			return getRuleContext(CastExpressionContext.class,0);
		}
		public List<TerminalNode> PlusPlus() { return getTokens(SimpleLangParser.PlusPlus); }
		public TerminalNode PlusPlus(int i) {
			return getToken(SimpleLangParser.PlusPlus, i);
		}
		public List<TerminalNode> MinusMinus() { return getTokens(SimpleLangParser.MinusMinus); }
		public TerminalNode MinusMinus(int i) {
			return getToken(SimpleLangParser.MinusMinus, i);
		}
		public TerminalNode Star() { return getToken(SimpleLangParser.Star, 0); }
		public TerminalNode Div() { return getToken(SimpleLangParser.Div, 0); }
		public TerminalNode Mod() { return getToken(SimpleLangParser.Mod, 0); }
		public TerminalNode Plus() { return getToken(SimpleLangParser.Plus, 0); }
		public TerminalNode Minus() { return getToken(SimpleLangParser.Minus, 0); }
		public TerminalNode LeftShift() { return getToken(SimpleLangParser.LeftShift, 0); }
		public TerminalNode RightShift() { return getToken(SimpleLangParser.RightShift, 0); }
		public TerminalNode Less() { return getToken(SimpleLangParser.Less, 0); }
		public TerminalNode Greater() { return getToken(SimpleLangParser.Greater, 0); }
		public TerminalNode LessEqual() { return getToken(SimpleLangParser.LessEqual, 0); }
		public TerminalNode GreaterEqual() { return getToken(SimpleLangParser.GreaterEqual, 0); }
		public TerminalNode Equal() { return getToken(SimpleLangParser.Equal, 0); }
		public TerminalNode NotEqual() { return getToken(SimpleLangParser.NotEqual, 0); }
		public TerminalNode And() { return getToken(SimpleLangParser.And, 0); }
		public TerminalNode Xor() { return getToken(SimpleLangParser.Xor, 0); }
		public TerminalNode Or() { return getToken(SimpleLangParser.Or, 0); }
		public TerminalNode AndAnd() { return getToken(SimpleLangParser.AndAnd, 0); }
		public TerminalNode OrOr() { return getToken(SimpleLangParser.OrOr, 0); }
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public TerminalNode Question() { return getToken(SimpleLangParser.Question, 0); }
		public AssignmentOperatorContext assignmentOperator() {
			return getRuleContext(AssignmentOperatorContext.class,0);
		}
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ArgumentExpressionListContext argumentExpressionList() {
			return getRuleContext(ArgumentExpressionListContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				setState(165);
				((ExpressionContext)_localctx).id = match(Identifier);

					((ExpressionContext)_localctx).exprRet =  new Identifier(((ExpressionContext)_localctx).id);
				    
				}
				break;
			case 2:
				{
				setState(167);
				((ExpressionContext)_localctx).c = match(Constant);

					((ExpressionContext)_localctx).exprRet =  new Constant(((ExpressionContext)_localctx).c.getText());
				    
				}
				break;
			case 3:
				{
				setState(169);
				((ExpressionContext)_localctx).c = match(Constant);

				      ((ExpressionContext)_localctx).exprRet =  new Constant(((ExpressionContext)_localctx).c.getText());
				      _localctx.exprRet.setLine(((ExpressionContext)_localctx).c.getLine());
				    
				}
				break;
			case 4:
				{
				setState(171);
				((ExpressionContext)_localctx).str = match(StringLiteral);

					((ExpressionContext)_localctx).exprRet =  new Literal(((ExpressionContext)_localctx).str.getText());
				      _localctx.exprRet.setLine(((ExpressionContext)_localctx).str.getLine());
				    
				}
				break;
			case 5:
				{
				setState(173);
				match(LeftParen);
				setState(174);
				((ExpressionContext)_localctx).e = expression(0);

				      ((ExpressionContext)_localctx).exprRet =  ((ExpressionContext)_localctx).e.exprRet;
				      _localctx.exprRet.notFirst();
				    
				setState(176);
				match(RightParen);
				}
				break;
			case 6:
				{
				setState(178);
				match(LeftParen);
				setState(179);
				((ExpressionContext)_localctx).t = typeName();
				setState(180);
				match(RightParen);
				setState(181);
				match(LeftBrace);
				setState(182);
				((ExpressionContext)_localctx).i = initializerList();
				((ExpressionContext)_localctx).exprRet =  new TIExpr(((ExpressionContext)_localctx).t.typeNameRet, ((ExpressionContext)_localctx).i.initializerListRet);
				setState(185);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Comma) {
					{
					setState(184);
					match(Comma);
					}
				}

				setState(187);
				match(RightBrace);
				}
				break;
			case 7:
				{
				PrefixExpr pe = new PrefixExpr();
				setState(198);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(196);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case PlusPlus:
							{
							setState(190);
							((ExpressionContext)_localctx).pp = match(PlusPlus);
							pe.addOp((((ExpressionContext)_localctx).pp!=null?((ExpressionContext)_localctx).pp.getText():null));
							}
							break;
						case MinusMinus:
							{
							setState(192);
							((ExpressionContext)_localctx).mm = match(MinusMinus);
							pe.addOp((((ExpressionContext)_localctx).mm!=null?((ExpressionContext)_localctx).mm.getText():null));
							}
							break;
						case Sizeof:
							{
							setState(194);
							((ExpressionContext)_localctx).s = match(Sizeof);
							pe.addOp((((ExpressionContext)_localctx).s!=null?((ExpressionContext)_localctx).s.getText():null));
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						} 
					}
					setState(200);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
				}
				setState(236);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
				case 1:
					{
					setState(201);
					((ExpressionContext)_localctx).id = match(Identifier);
					pe.setIdentifier((((ExpressionContext)_localctx).id!=null?((ExpressionContext)_localctx).id.getText():null));
					}
					break;
				case 2:
					{
					setState(203);
					((ExpressionContext)_localctx).c = match(Constant);
					pe.setConstant((((ExpressionContext)_localctx).c!=null?((ExpressionContext)_localctx).c.getText():null));
					}
					break;
				case 3:
					{
					setState(206); 
					_errHandler.sync(this);
					_alt = 1;
					do {
						switch (_alt) {
						case 1:
							{
							{
							setState(205);
							match(StringLiteral);
							}
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(208); 
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
					} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
					}
					break;
				case 4:
					{
					setState(210);
					match(LeftParen);
					setState(211);
					((ExpressionContext)_localctx).e = expression(0);
					setState(212);
					match(RightParen);
					pe.setExpr(((ExpressionContext)_localctx).e.exprRet); ((ExpressionContext)_localctx).e.exprRet.notFirst();
					}
					break;
				case 5:
					{
					setState(215);
					match(LeftParen);
					setState(216);
					((ExpressionContext)_localctx).t = typeName();
					setState(217);
					match(RightParen);
					setState(218);
					match(LeftBrace);
					setState(219);
					((ExpressionContext)_localctx).i = initializerList();

					            pe.setTIExpr(new TIExpr(((ExpressionContext)_localctx).t.typeNameRet, ((ExpressionContext)_localctx).i.initializerListRet));
					            
					setState(222);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==Comma) {
						{
						setState(221);
						match(Comma);
						}
					}

					setState(224);
					match(RightBrace);
					}
					break;
				case 6:
					{
					setState(226);
					((ExpressionContext)_localctx).u = unaryOperator();
					setState(227);
					((ExpressionContext)_localctx).c1 = castExpression();

					            pe.setUnaryOp(((ExpressionContext)_localctx).u.unaryOpRet);
					            pe.setCastExpr(((ExpressionContext)_localctx).c1.castExprRet);
					            ((ExpressionContext)_localctx).c1.castExprRet.getExpr().notFirst();
					            
					}
					break;
				case 7:
					{
					setState(230);
					match(Sizeof);
					setState(231);
					match(LeftParen);
					setState(232);
					((ExpressionContext)_localctx).t1 = typeName();
					pe.setTypeName(((ExpressionContext)_localctx).t1.typeNameRet); 
					setState(234);
					match(RightParen);
					}
					break;
				}
				((ExpressionContext)_localctx).exprRet =  pe;
				}
				break;
			case 8:
				{
				setState(239);
				match(LeftParen);
				setState(240);
				((ExpressionContext)_localctx).t = typeName();
				setState(241);
				match(RightParen);
				setState(242);
				((ExpressionContext)_localctx).ce = castExpression();
				((ExpressionContext)_localctx).exprRet =  new ExprCast(((ExpressionContext)_localctx).t.typeNameRet, ((ExpressionContext)_localctx).ce.castExprRet);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(355);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(353);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(247);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(248);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 15393162788864L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(249);
						((ExpressionContext)_localctx).e2 = expression(14);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(253);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(254);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==Plus || _la==Minus) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(255);
						((ExpressionContext)_localctx).e2 = expression(13);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(259);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(260);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==LeftShift || _la==RightShift) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(261);
						((ExpressionContext)_localctx).e2 = expression(12);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(265);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(266);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 32212254720L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(267);
						((ExpressionContext)_localctx).e2 = expression(11);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(271);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(272);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==Equal || _la==NotEqual) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(273);
						((ExpressionContext)_localctx).e2 = expression(10);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(277);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(278);
						((ExpressionContext)_localctx).op = match(And);
						setState(279);
						((ExpressionContext)_localctx).e2 = expression(9);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 7:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(283);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(284);
						((ExpressionContext)_localctx).op = match(Xor);
						setState(285);
						((ExpressionContext)_localctx).e2 = expression(8);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 8:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(289);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(290);
						((ExpressionContext)_localctx).op = match(Or);
						setState(291);
						((ExpressionContext)_localctx).e2 = expression(7);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 9:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(295);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(296);
						((ExpressionContext)_localctx).op = match(AndAnd);
						setState(297);
						((ExpressionContext)_localctx).e2 = expression(6);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 10:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(301);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(302);
						((ExpressionContext)_localctx).op = match(OrOr);
						setState(303);
						((ExpressionContext)_localctx).e2 = expression(5);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).op.getLine());
						}
						break;
					case 11:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(307);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(308);
						((ExpressionContext)_localctx).q = match(Question);
						setState(309);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(310);
						match(Colon);
						setState(311);
						((ExpressionContext)_localctx).e3 = expression(4);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst(); ((ExpressionContext)_localctx).e3.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new CondExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, ((ExpressionContext)_localctx).e3.exprRet); _localctx.exprRet.setLine(((ExpressionContext)_localctx).q.getLine());
						}
						break;
					case 12:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(315);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(316);
						((ExpressionContext)_localctx).a = assignmentOperator();
						setState(317);
						((ExpressionContext)_localctx).e2 = expression(3);
						((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						((ExpressionContext)_localctx).exprRet =  new BinaryExpr(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet, ((ExpressionContext)_localctx).a.assignmentOpRet); _localctx.exprRet.setLine(((ExpressionContext)_localctx).a.assignmentOpRet.getLine());
						}
						break;
					case 13:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(321);
						if (!(precpred(_ctx, 20))) throw new FailedPredicateException(this, "precpred(_ctx, 20)");
						setState(322);
						match(LeftBracket);
						setState(323);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(324);
						match(RightBracket);
						((ExpressionContext)_localctx).exprRet =  new ArrayIndexing(((ExpressionContext)_localctx).e1.exprRet, ((ExpressionContext)_localctx).e2.exprRet);  ((ExpressionContext)_localctx).e1.exprRet.notFirst(); ((ExpressionContext)_localctx).e2.exprRet.notFirst();
						}
						break;
					case 14:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.fe = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(327);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(328);
						((ExpressionContext)_localctx).lp = match(LeftParen);
						setState(329);
						((ExpressionContext)_localctx).fa = argumentExpressionList();
						setState(330);
						((ExpressionContext)_localctx).rp = match(RightParen);

						                ((ExpressionContext)_localctx).exprRet =  new FuncCall(
						                  ((ExpressionContext)_localctx).fe.exprRet,
												((ExpressionContext)_localctx).fa.argExprRet,
												((ExpressionContext)_localctx).lp
										);
						                _localctx.exprRet.setLine(((ExpressionContext)_localctx).lp.getLine());
							_localctx.exprRet.notFirst();
						              
						}
						break;
					case 15:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.fe = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(333);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(334);
						((ExpressionContext)_localctx).lp2 = match(LeftParen);
						setState(335);
						((ExpressionContext)_localctx).rp2 = match(RightParen);

						                ((ExpressionContext)_localctx).exprRet =  new FuncCall(
						                  ((ExpressionContext)_localctx).fe.exprRet,
						                  null
										);
						                _localctx.exprRet.setLine(((ExpressionContext)_localctx).lp2.getLine());
							_localctx.exprRet.notFirst();
						              
						}
						break;
					case 16:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.ue = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(337);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(338);
						((ExpressionContext)_localctx).pp = match(PlusPlus);
						((ExpressionContext)_localctx).exprRet =  new UnaryExpr(((ExpressionContext)_localctx).ue.exprRet, (((ExpressionContext)_localctx).pp!=null?((ExpressionContext)_localctx).pp.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).pp.getLine());  ((ExpressionContext)_localctx).ue.exprRet.notFirst();
						}
						break;
					case 17:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.ue2 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(340);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(341);
						((ExpressionContext)_localctx).mm = match(MinusMinus);
						((ExpressionContext)_localctx).exprRet =  new UnaryExpr(((ExpressionContext)_localctx).ue2.exprRet, (((ExpressionContext)_localctx).mm!=null?((ExpressionContext)_localctx).mm.getText():null)); _localctx.exprRet.setLine(((ExpressionContext)_localctx).mm.getLine());   ((ExpressionContext)_localctx).ue2.exprRet.notFirst();
						}
						break;
					case 18:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(343);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						((ExpressionContext)_localctx).exprRet =  new CommaExpr(((ExpressionContext)_localctx).e1.exprRet); ((ExpressionContext)_localctx).e1.exprRet.notFirst();
						setState(349); 
						_errHandler.sync(this);
						_alt = 1;
						do {
							switch (_alt) {
							case 1:
								{
								{
								setState(345);
								((ExpressionContext)_localctx).c = match(Comma);
								setState(346);
								((ExpressionContext)_localctx).e = expression(0);
								_localctx.exprRet.addExpr(((ExpressionContext)_localctx).e.exprRet); ((ExpressionContext)_localctx).e.exprRet.notFirst(); _localctx.exprRet.setLine(((ExpressionContext)_localctx).c.getLine());
								}
								}
								break;
							default:
								throw new NoViableAltException(this);
							}
							setState(351); 
							_errHandler.sync(this);
							_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
						} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
						}
						break;
					}
					} 
				}
				setState(357);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentExpressionListContext extends ParserRuleContext {
		public ArgExpr argExprRet;
		public ExpressionContext e;
		public ExpressionContext e1;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ArgumentExpressionListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argumentExpressionList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterArgumentExpressionList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitArgumentExpressionList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitArgumentExpressionList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentExpressionListContext argumentExpressionList() throws RecognitionException {
		ArgumentExpressionListContext _localctx = new ArgumentExpressionListContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_argumentExpressionList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(358);
			((ArgumentExpressionListContext)_localctx).e = expression(0);
			((ArgumentExpressionListContext)_localctx).argExprRet =  new ArgExpr(((ArgumentExpressionListContext)_localctx).e.exprRet);
			setState(366);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(360);
				match(Comma);
				setState(361);
				((ArgumentExpressionListContext)_localctx).e1 = expression(0);
				_localctx.argExprRet.addExpr(((ArgumentExpressionListContext)_localctx).e1.exprRet);
				}
				}
				setState(368);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnaryOperatorContext extends ParserRuleContext {
		public UnaryOperator unaryOpRet;
		public Token t;
		public TerminalNode And() { return getToken(SimpleLangParser.And, 0); }
		public TerminalNode Star() { return getToken(SimpleLangParser.Star, 0); }
		public TerminalNode Plus() { return getToken(SimpleLangParser.Plus, 0); }
		public TerminalNode Minus() { return getToken(SimpleLangParser.Minus, 0); }
		public TerminalNode Tilde() { return getToken(SimpleLangParser.Tilde, 0); }
		public TerminalNode Not() { return getToken(SimpleLangParser.Not, 0); }
		public UnaryOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterUnaryOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitUnaryOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitUnaryOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnaryOperatorContext unaryOperator() throws RecognitionException {
		UnaryOperatorContext _localctx = new UnaryOperatorContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_unaryOperator);
		try {
			setState(381);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case And:
				enterOuterAlt(_localctx, 1);
				{
				setState(369);
				((UnaryOperatorContext)_localctx).t = match(And);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			case Star:
				enterOuterAlt(_localctx, 2);
				{
				setState(371);
				((UnaryOperatorContext)_localctx).t = match(Star);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			case Plus:
				enterOuterAlt(_localctx, 3);
				{
				setState(373);
				((UnaryOperatorContext)_localctx).t = match(Plus);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			case Minus:
				enterOuterAlt(_localctx, 4);
				{
				setState(375);
				((UnaryOperatorContext)_localctx).t = match(Minus);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			case Tilde:
				enterOuterAlt(_localctx, 5);
				{
				setState(377);
				((UnaryOperatorContext)_localctx).t = match(Tilde);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			case Not:
				enterOuterAlt(_localctx, 6);
				{
				setState(379);
				((UnaryOperatorContext)_localctx).t = match(Not);
				((UnaryOperatorContext)_localctx).unaryOpRet =  new UnaryOperator((((UnaryOperatorContext)_localctx).t!=null?((UnaryOperatorContext)_localctx).t.getText():null));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CastExpressionContext extends ParserRuleContext {
		public CastExpr castExprRet;
		public TypeNameContext t;
		public CastExpressionContext c;
		public ExpressionContext e;
		public Token n;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TypeNameContext typeName() {
			return getRuleContext(TypeNameContext.class,0);
		}
		public CastExpressionContext castExpression() {
			return getRuleContext(CastExpressionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DigitSequence() { return getToken(SimpleLangParser.DigitSequence, 0); }
		public CastExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_castExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterCastExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitCastExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitCastExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CastExpressionContext castExpression() throws RecognitionException {
		CastExpressionContext _localctx = new CastExpressionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_castExpression);
		try {
			setState(398);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				((CastExpressionContext)_localctx).castExprRet =  new CastExpr();
				setState(384);
				match(LeftParen);
				setState(385);
				((CastExpressionContext)_localctx).t = typeName();
				_localctx.castExprRet.setTypeName(((CastExpressionContext)_localctx).t.typeNameRet);
				setState(387);
				match(RightParen);
				setState(388);
				((CastExpressionContext)_localctx).c = castExpression();
				_localctx.castExprRet.setCastExpr(((CastExpressionContext)_localctx).c.castExprRet);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				((CastExpressionContext)_localctx).castExprRet =  new CastExpr();
				setState(392);
				((CastExpressionContext)_localctx).e = expression(0);
				_localctx.castExprRet.setExpr(((CastExpressionContext)_localctx).e.exprRet);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				((CastExpressionContext)_localctx).castExprRet =  new CastExpr();
				setState(396);
				((CastExpressionContext)_localctx).n = match(DigitSequence);
				_localctx.castExprRet.setNum((((CastExpressionContext)_localctx).n!=null?((CastExpressionContext)_localctx).n.getText():null));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentOperatorContext extends ParserRuleContext {
		public AssignmentOp assignmentOpRet;
		public Token t;
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public TerminalNode StarAssign() { return getToken(SimpleLangParser.StarAssign, 0); }
		public TerminalNode DivAssign() { return getToken(SimpleLangParser.DivAssign, 0); }
		public TerminalNode ModAssign() { return getToken(SimpleLangParser.ModAssign, 0); }
		public TerminalNode PlusAssign() { return getToken(SimpleLangParser.PlusAssign, 0); }
		public TerminalNode MinusAssign() { return getToken(SimpleLangParser.MinusAssign, 0); }
		public TerminalNode LeftShiftAssign() { return getToken(SimpleLangParser.LeftShiftAssign, 0); }
		public TerminalNode RightShiftAssign() { return getToken(SimpleLangParser.RightShiftAssign, 0); }
		public TerminalNode AndAssign() { return getToken(SimpleLangParser.AndAssign, 0); }
		public TerminalNode XorAssign() { return getToken(SimpleLangParser.XorAssign, 0); }
		public TerminalNode OrAssign() { return getToken(SimpleLangParser.OrAssign, 0); }
		public AssignmentOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterAssignmentOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitAssignmentOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitAssignmentOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentOperatorContext assignmentOperator() throws RecognitionException {
		AssignmentOperatorContext _localctx = new AssignmentOperatorContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_assignmentOperator);
		try {
			setState(422);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Assign:
				enterOuterAlt(_localctx, 1);
				{
				setState(400);
				((AssignmentOperatorContext)_localctx).t = match(Assign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case StarAssign:
				enterOuterAlt(_localctx, 2);
				{
				setState(402);
				((AssignmentOperatorContext)_localctx).t = match(StarAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case DivAssign:
				enterOuterAlt(_localctx, 3);
				{
				setState(404);
				((AssignmentOperatorContext)_localctx).t = match(DivAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case ModAssign:
				enterOuterAlt(_localctx, 4);
				{
				setState(406);
				((AssignmentOperatorContext)_localctx).t = match(ModAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case PlusAssign:
				enterOuterAlt(_localctx, 5);
				{
				setState(408);
				((AssignmentOperatorContext)_localctx).t = match(PlusAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case MinusAssign:
				enterOuterAlt(_localctx, 6);
				{
				setState(410);
				((AssignmentOperatorContext)_localctx).t = match(MinusAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case LeftShiftAssign:
				enterOuterAlt(_localctx, 7);
				{
				setState(412);
				((AssignmentOperatorContext)_localctx).t = match(LeftShiftAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case RightShiftAssign:
				enterOuterAlt(_localctx, 8);
				{
				setState(414);
				((AssignmentOperatorContext)_localctx).t = match(RightShiftAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case AndAssign:
				enterOuterAlt(_localctx, 9);
				{
				setState(416);
				((AssignmentOperatorContext)_localctx).t = match(AndAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case XorAssign:
				enterOuterAlt(_localctx, 10);
				{
				setState(418);
				((AssignmentOperatorContext)_localctx).t = match(XorAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			case OrAssign:
				enterOuterAlt(_localctx, 11);
				{
				setState(420);
				((AssignmentOperatorContext)_localctx).t = match(OrAssign);
				((AssignmentOperatorContext)_localctx).assignmentOpRet =  new AssignmentOp((((AssignmentOperatorContext)_localctx).t!=null?((AssignmentOperatorContext)_localctx).t.getText():null)); _localctx.assignmentOpRet.setLine(((AssignmentOperatorContext)_localctx).t.getLine());
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public Declaration declarationRet;
		public DeclarationSpecifiersContext d;
		public InitDeclaratorListContext i;
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public List<TerminalNode> Indent() { return getTokens(SimpleLangParser.Indent); }
		public TerminalNode Indent(int i) {
			return getToken(SimpleLangParser.Indent, i);
		}
		public InitDeclaratorListContext initDeclaratorList() {
			return getRuleContext(InitDeclaratorListContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_declaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(427);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Newline || _la==Indent) {
				{
				{
				setState(424);
				_la = _input.LA(1);
				if ( !(_la==Newline || _la==Indent) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(429);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(430);
			((DeclarationContext)_localctx).d = declarationSpecifiers();

				((DeclarationContext)_localctx).declarationRet =  new Declaration(((DeclarationContext)_localctx).d.declarationSpecifiersRet);
			        _localctx.declarationRet.setLine(((DeclarationContext)_localctx).d.declarationSpecifiersRet.getLine());

			      
			setState(435);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 25)) & ~0x3f) == 0 && ((1L << (_la - 25)) & 35184372154369L) != 0)) {
				{
				setState(432);
				((DeclarationContext)_localctx).i = initDeclaratorList();

				          _localctx.declarationRet.setInitDecList(((DeclarationContext)_localctx).i.initDeclaratorListRet);
				        
				}
			}

			setState(437);
			match(Newline);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationSpecifiersContext extends ParserRuleContext {
		public DeclarationSpecifiers declarationSpecifiersRet;
		public DeclarationSpecifierContext first;
		public DeclarationSpecifierContext next;
		public List<DeclarationSpecifierContext> declarationSpecifier() {
			return getRuleContexts(DeclarationSpecifierContext.class);
		}
		public DeclarationSpecifierContext declarationSpecifier(int i) {
			return getRuleContext(DeclarationSpecifierContext.class,i);
		}
		public DeclarationSpecifiersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationSpecifiers; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationSpecifiers(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationSpecifiers(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationSpecifiers(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationSpecifiersContext declarationSpecifiers() throws RecognitionException {
		DeclarationSpecifiersContext _localctx = new DeclarationSpecifiersContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_declarationSpecifiers);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{

			       ((DeclarationSpecifiersContext)_localctx).declarationSpecifiersRet =  new DeclarationSpecifiers();
			     
			setState(440);
			((DeclarationSpecifiersContext)_localctx).first = declarationSpecifier();

			       _localctx.declarationSpecifiersRet.addDeclarationSpecifier(((DeclarationSpecifiersContext)_localctx).first.declarationSpecifierRet);
			       _localctx.declarationSpecifiersRet.setLine(((DeclarationSpecifiersContext)_localctx).first.declarationSpecifierRet.getLine());
			     
			setState(447);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(442);
					((DeclarationSpecifiersContext)_localctx).next = declarationSpecifier();

					         _localctx.declarationSpecifiersRet.addDeclarationSpecifier(((DeclarationSpecifiersContext)_localctx).next.declarationSpecifierRet);
					       
					}
					} 
				}
				setState(449);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationSpecifierContext extends ParserRuleContext {
		public DeclarationSpecifier declarationSpecifierRet;
		public Token td;
		public TypeSpecifierContext ts;
		public Token id;
		public TypeSpecifierContext ts2;
		public Token c;
		public TerminalNode Typedef() { return getToken(SimpleLangParser.Typedef, 0); }
		public TypeSpecifierContext typeSpecifier() {
			return getRuleContext(TypeSpecifierContext.class,0);
		}
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TerminalNode Const() { return getToken(SimpleLangParser.Const, 0); }
		public DeclarationSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarationSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarationSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarationSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarationSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationSpecifierContext declarationSpecifier() throws RecognitionException {
		DeclarationSpecifierContext _localctx = new DeclarationSpecifierContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_declarationSpecifier);
		try {
			setState(460);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Typedef:
				enterOuterAlt(_localctx, 1);
				{
				setState(450);
				((DeclarationSpecifierContext)_localctx).td = match(Typedef);
				setState(451);
				((DeclarationSpecifierContext)_localctx).ts = typeSpecifier();
				setState(452);
				((DeclarationSpecifierContext)_localctx).id = match(Identifier);

					TypedefSpecifier tspec = new TypedefSpecifier();
					tspec.setAliasName(((DeclarationSpecifierContext)_localctx).id.getText());
				        tspec.setTypeSpecifier(((DeclarationSpecifierContext)_localctx).ts.typeSpecifierRet);
				        tspec.setLine(((DeclarationSpecifierContext)_localctx).td.getLine());
				                tspec.setRawType(((DeclarationSpecifierContext)_localctx).td.getText());

					((DeclarationSpecifierContext)_localctx).declarationSpecifierRet =  tspec;
				    
				}
				break;
			case Char:
			case Double:
			case Float:
			case Int:
			case Long:
			case Short:
			case Signed:
			case Unsigned:
			case Void:
			case Bool:
			case Identifier:
				enterOuterAlt(_localctx, 2);
				{
				setState(455);
				((DeclarationSpecifierContext)_localctx).ts2 = typeSpecifier();

				        ((DeclarationSpecifierContext)_localctx).declarationSpecifierRet =  new DeclarationSpecifier();
				        _localctx.declarationSpecifierRet.setTypeSpecifier(((DeclarationSpecifierContext)_localctx).ts2.typeSpecifierRet);
				        _localctx.declarationSpecifierRet.setLine(((DeclarationSpecifierContext)_localctx).ts2.typeSpecifierRet.getLine());
				    
				}
				break;
			case Const:
				enterOuterAlt(_localctx, 3);
				{
				setState(458);
				((DeclarationSpecifierContext)_localctx).c = match(Const);

				        ((DeclarationSpecifierContext)_localctx).declarationSpecifierRet =  new ConstSpecifier(((DeclarationSpecifierContext)_localctx).c);
				        _localctx.declarationSpecifierRet.setLine(((DeclarationSpecifierContext)_localctx).c.getLine());
				    
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitDeclaratorListContext extends ParserRuleContext {
		public InitDeclaratorList initDeclaratorListRet;
		public InitDeclaratorContext i;
		public InitDeclaratorContext i1;
		public List<InitDeclaratorContext> initDeclarator() {
			return getRuleContexts(InitDeclaratorContext.class);
		}
		public InitDeclaratorContext initDeclarator(int i) {
			return getRuleContext(InitDeclaratorContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public InitDeclaratorListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initDeclaratorList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitDeclaratorList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitDeclaratorList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitDeclaratorList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitDeclaratorListContext initDeclaratorList() throws RecognitionException {
		InitDeclaratorListContext _localctx = new InitDeclaratorListContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_initDeclaratorList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(462);
			((InitDeclaratorListContext)_localctx).i = initDeclarator();

			      ((InitDeclaratorListContext)_localctx).initDeclaratorListRet =  new InitDeclaratorList(((InitDeclaratorListContext)_localctx).i.initDeclaratorRet);
			      _localctx.initDeclaratorListRet.setLine(((InitDeclaratorListContext)_localctx).i.initDeclaratorRet.getLine());
			    
			setState(470);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(464);
				match(Comma);
				setState(465);
				((InitDeclaratorListContext)_localctx).i1 = initDeclarator();

				        _localctx.initDeclaratorListRet.addInitDeclarator(((InitDeclaratorListContext)_localctx).i1.initDeclaratorRet);
				      
				}
				}
				setState(472);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitDeclaratorContext extends ParserRuleContext {
		public InitDeclarator initDeclaratorRet;
		public DeclaratorContext d;
		public InitializerContext i;
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public InitializerContext initializer() {
			return getRuleContext(InitializerContext.class,0);
		}
		public InitDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitDeclaratorContext initDeclarator() throws RecognitionException {
		InitDeclaratorContext _localctx = new InitDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_initDeclarator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(473);
			((InitDeclaratorContext)_localctx).d = declarator();

				((InitDeclaratorContext)_localctx).initDeclaratorRet =  new InitDeclarator(((InitDeclaratorContext)_localctx).d.declaratorRet);
				_localctx.initDeclaratorRet.setLine(((InitDeclaratorContext)_localctx).d.declaratorRet.getLine());
			      
			setState(479);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Assign) {
				{
				setState(475);
				match(Assign);
				setState(476);
				((InitDeclaratorContext)_localctx).i = initializer();

				        _localctx.initDeclaratorRet.setInitializer(((InitDeclaratorContext)_localctx).i.initializerRet);
				      
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeSpecifierContext extends ParserRuleContext {
		public TypeSpecifier typeSpecifierRet;
		public Token t;
		public TerminalNode Void() { return getToken(SimpleLangParser.Void, 0); }
		public TerminalNode Char() { return getToken(SimpleLangParser.Char, 0); }
		public TerminalNode Short() { return getToken(SimpleLangParser.Short, 0); }
		public TerminalNode Int() { return getToken(SimpleLangParser.Int, 0); }
		public TerminalNode Long() { return getToken(SimpleLangParser.Long, 0); }
		public TerminalNode Float() { return getToken(SimpleLangParser.Float, 0); }
		public TerminalNode Double() { return getToken(SimpleLangParser.Double, 0); }
		public TerminalNode Signed() { return getToken(SimpleLangParser.Signed, 0); }
		public TerminalNode Unsigned() { return getToken(SimpleLangParser.Unsigned, 0); }
		public TerminalNode Bool() { return getToken(SimpleLangParser.Bool, 0); }
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TypeSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTypeSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTypeSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTypeSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeSpecifierContext typeSpecifier() throws RecognitionException {
		TypeSpecifierContext _localctx = new TypeSpecifierContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_typeSpecifier);
		try {
			setState(503);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Void:
				enterOuterAlt(_localctx, 1);
				{
				setState(481);
				((TypeSpecifierContext)_localctx).t = match(Void);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Char:
				enterOuterAlt(_localctx, 2);
				{
				setState(483);
				((TypeSpecifierContext)_localctx).t = match(Char);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Short:
				enterOuterAlt(_localctx, 3);
				{
				setState(485);
				((TypeSpecifierContext)_localctx).t = match(Short);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Int:
				enterOuterAlt(_localctx, 4);
				{
				setState(487);
				((TypeSpecifierContext)_localctx).t = match(Int);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Long:
				enterOuterAlt(_localctx, 5);
				{
				setState(489);
				((TypeSpecifierContext)_localctx).t = match(Long);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Float:
				enterOuterAlt(_localctx, 6);
				{
				setState(491);
				((TypeSpecifierContext)_localctx).t = match(Float);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Double:
				enterOuterAlt(_localctx, 7);
				{
				setState(493);
				((TypeSpecifierContext)_localctx).t = match(Double);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Signed:
				enterOuterAlt(_localctx, 8);
				{
				setState(495);
				((TypeSpecifierContext)_localctx).t = match(Signed);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Unsigned:
				enterOuterAlt(_localctx, 9);
				{
				setState(497);
				((TypeSpecifierContext)_localctx).t = match(Unsigned);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Bool:
				enterOuterAlt(_localctx, 10);
				{
				setState(499);
				((TypeSpecifierContext)_localctx).t = match(Bool);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			case Identifier:
				enterOuterAlt(_localctx, 11);
				{
				setState(501);
				((TypeSpecifierContext)_localctx).t = match(Identifier);
				 ((TypeSpecifierContext)_localctx).typeSpecifierRet =  new TypeSpecifier(((TypeSpecifierContext)_localctx).t); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecifierQualifierListContext extends ParserRuleContext {
		public SpecifierQualifierList specifierQualifierListRet;
		public TypeSpecifierContext t;
		public Token Const;
		public SpecifierQualifierListContext s;
		public TypeSpecifierContext typeSpecifier() {
			return getRuleContext(TypeSpecifierContext.class,0);
		}
		public List<TerminalNode> Const() { return getTokens(SimpleLangParser.Const); }
		public TerminalNode Const(int i) {
			return getToken(SimpleLangParser.Const, i);
		}
		public SpecifierQualifierListContext specifierQualifierList() {
			return getRuleContext(SpecifierQualifierListContext.class,0);
		}
		public SpecifierQualifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specifierQualifierList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterSpecifierQualifierList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitSpecifierQualifierList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitSpecifierQualifierList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpecifierQualifierListContext specifierQualifierList() throws RecognitionException {
		SpecifierQualifierListContext _localctx = new SpecifierQualifierListContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_specifierQualifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(505);
			((SpecifierQualifierListContext)_localctx).t = typeSpecifier();

				((SpecifierQualifierListContext)_localctx).specifierQualifierListRet =  new SpecifierQualifierList(((SpecifierQualifierListContext)_localctx).t.typeSpecifierRet);
			    
			setState(511);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Const) {
				{
				{
				setState(507);
				((SpecifierQualifierListContext)_localctx).Const = match(Const);
				}
				}
				setState(513);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(517);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 23291144L) != 0) || _la==Identifier) {
				{
				setState(514);
				((SpecifierQualifierListContext)_localctx).s = specifierQualifierList();

				        _localctx.specifierQualifierListRet.setSpecifierQualifierList(
				            ((SpecifierQualifierListContext)_localctx).s.specifierQualifierListRet
				        );
				      
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclaratorContext extends ParserRuleContext {
		public Declarator declaratorRet;
		public PointerContext p;
		public DirectDeclaratorContext d;
		public DirectDeclaratorContext directDeclarator() {
			return getRuleContext(DirectDeclaratorContext.class,0);
		}
		public PointerContext pointer() {
			return getRuleContext(PointerContext.class,0);
		}
		public DeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaratorContext declarator() throws RecognitionException {
		DeclaratorContext _localctx = new DeclaratorContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_declarator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((DeclaratorContext)_localctx).declaratorRet =  new Declarator();
			setState(523);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==Star) {
				{
				setState(520);
				((DeclaratorContext)_localctx).p = pointer();
				_localctx.declaratorRet.setPointer(((DeclaratorContext)_localctx).p.pointerRet);
				}
			}

			setState(525);
			((DeclaratorContext)_localctx).d = directDeclarator(0);
			_localctx.declaratorRet.setDirectDec(((DeclaratorContext)_localctx).d.directDecRet); _localctx.declaratorRet.setLine(((DeclaratorContext)_localctx).d.directDecRet.getLine());
			        
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DirectDeclaratorContext extends ParserRuleContext {
		public DirectDec directDecRet;
		public DirectDeclaratorContext d1;
		public DirectDeclaratorContext d2;
		public Token id;
		public Token lp;
		public DeclaratorContext d;
		public Token rp;
		public Token lb;
		public ExpressionContext e;
		public Token rb;
		public Token lp2;
		public ParameterListContext p;
		public IdentifierListContext i;
		public Token rp2;
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public DirectDeclaratorContext directDeclarator() {
			return getRuleContext(DirectDeclaratorContext.class,0);
		}
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public IdentifierListContext identifierList() {
			return getRuleContext(IdentifierListContext.class,0);
		}
		public DirectDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_directDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDirectDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDirectDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDirectDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DirectDeclaratorContext directDeclarator() throws RecognitionException {
		return directDeclarator(0);
	}

	private DirectDeclaratorContext directDeclarator(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DirectDeclaratorContext _localctx = new DirectDeclaratorContext(_ctx, _parentState);
		DirectDeclaratorContext _prevctx = _localctx;
		int _startState = 36;
		enterRecursionRule(_localctx, 36, RULE_directDeclarator, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(536);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Identifier:
				{
				setState(529);
				((DirectDeclaratorContext)_localctx).id = match(Identifier);

					((DirectDeclaratorContext)_localctx).directDecRet =  new DirectDec(new Identifier(((DirectDeclaratorContext)_localctx).id));
				    
				}
				break;
			case LeftParen:
				{
				setState(531);
				((DirectDeclaratorContext)_localctx).lp = match(LeftParen);
				setState(532);
				((DirectDeclaratorContext)_localctx).d = declarator();
				setState(533);
				((DirectDeclaratorContext)_localctx).rp = match(RightParen);

				      ((DirectDeclaratorContext)_localctx).directDecRet =  new DirectDec();
				      _localctx.directDecRet.setDeclarator(((DirectDeclaratorContext)_localctx).d.declaratorRet);
					_localctx.directDecRet.setLine(((DirectDeclaratorContext)_localctx).lp.getLine());
				    
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(561);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(559);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
					case 1:
						{
						_localctx = new DirectDeclaratorContext(_parentctx, _parentState);
						_localctx.d1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directDeclarator);
						setState(538);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(539);
						((DirectDeclaratorContext)_localctx).lb = match(LeftBracket);

						                ((DirectDeclaratorContext)_localctx).directDecRet =  new DirectDec();
						                _localctx.directDecRet.setDirectDec(((DirectDeclaratorContext)_localctx).d1.directDecRet);
						                _localctx.directDecRet.setLine(((DirectDeclaratorContext)_localctx).lb.getLine());
						              
						setState(544);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
							{
							setState(541);
							((DirectDeclaratorContext)_localctx).e = expression(0);

							                  _localctx.directDecRet.setExpr(((DirectDeclaratorContext)_localctx).e.exprRet);
							                
							}
						}

						setState(546);
						((DirectDeclaratorContext)_localctx).rb = match(RightBracket);
						}
						break;
					case 2:
						{
						_localctx = new DirectDeclaratorContext(_parentctx, _parentState);
						_localctx.d2 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directDeclarator);
						setState(547);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(548);
						((DirectDeclaratorContext)_localctx).lp2 = match(LeftParen);

						                ((DirectDeclaratorContext)_localctx).directDecRet =  new DirectDec();
						                _localctx.directDecRet.setDirectDec(((DirectDeclaratorContext)_localctx).d2.directDecRet);
						                _localctx.directDecRet.setLine(((DirectDeclaratorContext)_localctx).lp2.getLine());
						              
						setState(556);
						_errHandler.sync(this);
						switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
						case 1:
							{
							setState(550);
							((DirectDeclaratorContext)_localctx).p = parameterList();

							                  _localctx.directDecRet.setParameterList(((DirectDeclaratorContext)_localctx).p.parameterListRet);
							                
							}
							break;
						case 2:
							{
							setState(553);
							((DirectDeclaratorContext)_localctx).i = identifierList();

							                  _localctx.directDecRet.setIdentifierList(((DirectDeclaratorContext)_localctx).i.identifierListRet);
							                
							}
							break;
						}
						setState(558);
						((DirectDeclaratorContext)_localctx).rp2 = match(RightParen);
						}
						break;
					}
					} 
				}
				setState(563);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,39,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PointerContext extends ParserRuleContext {
		public Pointer pointerRet;
		public List<TerminalNode> Star() { return getTokens(SimpleLangParser.Star); }
		public TerminalNode Star(int i) {
			return getToken(SimpleLangParser.Star, i);
		}
		public List<TerminalNode> Const() { return getTokens(SimpleLangParser.Const); }
		public TerminalNode Const(int i) {
			return getToken(SimpleLangParser.Const, i);
		}
		public PointerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pointer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterPointer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitPointer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitPointer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PointerContext pointer() throws RecognitionException {
		PointerContext _localctx = new PointerContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_pointer);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((PointerContext)_localctx).pointerRet =  new Pointer();
			setState(573); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				{
				setState(565);
				match(Star);
				}
				setState(571);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Const) {
					{
					setState(567); 
					_errHandler.sync(this);
					_la = _input.LA(1);
					do {
						{
						{
						setState(566);
						match(Const);
						}
						}
						setState(569); 
						_errHandler.sync(this);
						_la = _input.LA(1);
					} while ( _la==Const );
					}
				}

				}
				}
				setState(575); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Star );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterListContext extends ParserRuleContext {
		public ParameterList parameterListRet;
		public ParameterDeclarationContext p;
		public ParameterDeclarationContext p1;
		public List<ParameterDeclarationContext> parameterDeclaration() {
			return getRuleContexts(ParameterDeclarationContext.class);
		}
		public ParameterDeclarationContext parameterDeclaration(int i) {
			return getRuleContext(ParameterDeclarationContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ParameterListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterParameterList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitParameterList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitParameterList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterListContext parameterList() throws RecognitionException {
		ParameterListContext _localctx = new ParameterListContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_parameterList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(577);
			((ParameterListContext)_localctx).p = parameterDeclaration();
			((ParameterListContext)_localctx).parameterListRet =  new ParameterList(((ParameterListContext)_localctx).p.parameterDecRet);
			setState(585);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(579);
				match(Comma);
				setState(580);
				((ParameterListContext)_localctx).p1 = parameterDeclaration();
				_localctx.parameterListRet.addParameterDec(((ParameterListContext)_localctx).p1.parameterDecRet);
				}
				}
				setState(587);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterDeclarationContext extends ParserRuleContext {
		public ParameterDec parameterDecRet;
		public DeclarationSpecifiersContext d;
		public DeclaratorContext d2;
		public AbstractDeclaratorContext a;
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public DeclaratorContext declarator() {
			return getRuleContext(DeclaratorContext.class,0);
		}
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public ParameterDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameterDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterParameterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitParameterDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitParameterDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterDeclarationContext parameterDeclaration() throws RecognitionException {
		ParameterDeclarationContext _localctx = new ParameterDeclarationContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_parameterDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(588);
			((ParameterDeclarationContext)_localctx).d = declarationSpecifiers();
			((ParameterDeclarationContext)_localctx).parameterDecRet =  new ParameterDec(((ParameterDeclarationContext)_localctx).d.declarationSpecifiersRet);
			setState(598);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
			case 1:
				{
				setState(590);
				((ParameterDeclarationContext)_localctx).d2 = declarator();
				_localctx.parameterDecRet.setDeclarator(((ParameterDeclarationContext)_localctx).d2.declaratorRet);
				}
				break;
			case 2:
				{
				setState(596);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199191027712L) != 0)) {
					{
					setState(593);
					((ParameterDeclarationContext)_localctx).a = abstractDeclarator();
					_localctx.parameterDecRet.setAbstractDec(((ParameterDeclarationContext)_localctx).a.abstractDecRet);
					}
				}

				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierListContext extends ParserRuleContext {
		public IdentifierList identifierListRet;
		public Token id;
		public Token id1;
		public List<TerminalNode> Identifier() { return getTokens(SimpleLangParser.Identifier); }
		public TerminalNode Identifier(int i) {
			return getToken(SimpleLangParser.Identifier, i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public IdentifierListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifierList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterIdentifierList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitIdentifierList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitIdentifierList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierListContext identifierList() throws RecognitionException {
		IdentifierListContext _localctx = new IdentifierListContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_identifierList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(600);
			((IdentifierListContext)_localctx).id = match(Identifier);
			((IdentifierListContext)_localctx).identifierListRet =  new IdentifierList((((IdentifierListContext)_localctx).id!=null?((IdentifierListContext)_localctx).id.getText():null));
			setState(607);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(602);
				match(Comma);
				setState(603);
				((IdentifierListContext)_localctx).id1 = match(Identifier);
				_localctx.identifierListRet.addIdentifier((((IdentifierListContext)_localctx).id1!=null?((IdentifierListContext)_localctx).id1.getText():null));
				}
				}
				setState(609);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeNameContext extends ParserRuleContext {
		public TypeName typeNameRet;
		public SpecifierQualifierListContext s;
		public AbstractDeclaratorContext a;
		public SpecifierQualifierListContext specifierQualifierList() {
			return getRuleContext(SpecifierQualifierListContext.class,0);
		}
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public TypeNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterTypeName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitTypeName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitTypeName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeNameContext typeName() throws RecognitionException {
		TypeNameContext _localctx = new TypeNameContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_typeName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(610);
			((TypeNameContext)_localctx).s = specifierQualifierList();
			((TypeNameContext)_localctx).typeNameRet =  new TypeName(((TypeNameContext)_localctx).s.specifierQualifierListRet);
			setState(615);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2199191027712L) != 0)) {
				{
				setState(612);
				((TypeNameContext)_localctx).a = abstractDeclarator();
				_localctx.typeNameRet.setAbstractDec(((TypeNameContext)_localctx).a.abstractDecRet);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AbstractDeclaratorContext extends ParserRuleContext {
		public AbstractDec abstractDecRet;
		public PointerContext p;
		public DirectAbstractDeclaratorContext d;
		public PointerContext pointer() {
			return getRuleContext(PointerContext.class,0);
		}
		public DirectAbstractDeclaratorContext directAbstractDeclarator() {
			return getRuleContext(DirectAbstractDeclaratorContext.class,0);
		}
		public AbstractDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abstractDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterAbstractDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitAbstractDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitAbstractDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AbstractDeclaratorContext abstractDeclarator() throws RecognitionException {
		AbstractDeclaratorContext _localctx = new AbstractDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_abstractDeclarator);
		int _la;
		try {
			setState(630);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,49,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				((AbstractDeclaratorContext)_localctx).abstractDecRet =  new AbstractDec();
				setState(618);
				((AbstractDeclaratorContext)_localctx).p = pointer();
				_localctx.abstractDecRet.setPointer(((AbstractDeclaratorContext)_localctx).p.pointerRet);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				((AbstractDeclaratorContext)_localctx).abstractDecRet =  new AbstractDec();
				setState(625);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Star) {
					{
					setState(622);
					((AbstractDeclaratorContext)_localctx).p = pointer();
					_localctx.abstractDecRet.setPointer(((AbstractDeclaratorContext)_localctx).p.pointerRet);
					}
				}

				setState(627);
				((AbstractDeclaratorContext)_localctx).d = directAbstractDeclarator(0);
				_localctx.abstractDecRet.setDirectAbsDec(((AbstractDeclaratorContext)_localctx).d.directAbsDecRet);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DirectAbstractDeclaratorContext extends ParserRuleContext {
		public DirectAbsDec directAbsDecRet;
		public DirectAbstractDeclaratorContext d;
		public ExpressionContext e;
		public AbstractDeclaratorContext a;
		public ParameterListContext p;
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public AbstractDeclaratorContext abstractDeclarator() {
			return getRuleContext(AbstractDeclaratorContext.class,0);
		}
		public ParameterListContext parameterList() {
			return getRuleContext(ParameterListContext.class,0);
		}
		public DirectAbstractDeclaratorContext directAbstractDeclarator() {
			return getRuleContext(DirectAbstractDeclaratorContext.class,0);
		}
		public DirectAbstractDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_directAbstractDeclarator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDirectAbstractDeclarator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDirectAbstractDeclarator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDirectAbstractDeclarator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DirectAbstractDeclaratorContext directAbstractDeclarator() throws RecognitionException {
		return directAbstractDeclarator(0);
	}

	private DirectAbstractDeclaratorContext directAbstractDeclarator(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DirectAbstractDeclaratorContext _localctx = new DirectAbstractDeclaratorContext(_ctx, _parentState);
		DirectAbstractDeclaratorContext _prevctx = _localctx;
		int _startState = 50;
		enterRecursionRule(_localctx, 50, RULE_directAbstractDeclarator, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(654);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LeftBracket:
				{
				((DirectAbstractDeclaratorContext)_localctx).directAbsDecRet =  new DirectAbsDec();
				setState(634);
				match(LeftBracket);
				setState(638);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
					{
					setState(635);
					((DirectAbstractDeclaratorContext)_localctx).e = expression(0);
					_localctx.directAbsDecRet.setExpr(((DirectAbstractDeclaratorContext)_localctx).e.exprRet);
					}
				}

				setState(640);
				match(RightBracket);
				}
				break;
			case LeftParen:
				{
				((DirectAbstractDeclaratorContext)_localctx).directAbsDecRet =  new DirectAbsDec();
				setState(642);
				match(LeftParen);
				setState(651);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LeftParen:
				case LeftBracket:
				case Star:
					{
					setState(643);
					((DirectAbstractDeclaratorContext)_localctx).a = abstractDeclarator();
					_localctx.directAbsDecRet.setAbstractDec(((DirectAbstractDeclaratorContext)_localctx).a.abstractDecRet);
					}
					break;
				case Char:
				case Const:
				case Double:
				case Float:
				case Int:
				case Long:
				case Short:
				case Signed:
				case Typedef:
				case Unsigned:
				case Void:
				case Bool:
				case RightParen:
				case Identifier:
					{
					setState(649);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 24339736L) != 0) || _la==Identifier) {
						{
						setState(646);
						((DirectAbstractDeclaratorContext)_localctx).p = parameterList();
						_localctx.directAbsDecRet.setParameterList(((DirectAbstractDeclaratorContext)_localctx).p.parameterListRet);
						}
					}

					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(653);
				match(RightParen);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(678);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(676);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
					case 1:
						{
						_localctx = new DirectAbstractDeclaratorContext(_parentctx, _parentState);
						_localctx.d = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directAbstractDeclarator);
						setState(656);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						((DirectAbstractDeclaratorContext)_localctx).directAbsDecRet =  new DirectAbsDec();
						_localctx.directAbsDecRet.setDirectAbsDec(((DirectAbstractDeclaratorContext)_localctx).d.directAbsDecRet);
						setState(659);
						match(LeftBracket);
						setState(663);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
							{
							setState(660);
							((DirectAbstractDeclaratorContext)_localctx).e = expression(0);
							_localctx.directAbsDecRet.setExpr(((DirectAbstractDeclaratorContext)_localctx).e.exprRet);
							}
						}

						setState(665);
						match(RightBracket);
						}
						break;
					case 2:
						{
						_localctx = new DirectAbstractDeclaratorContext(_parentctx, _parentState);
						_localctx.d = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_directAbstractDeclarator);
						setState(666);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						((DirectAbstractDeclaratorContext)_localctx).directAbsDecRet =  new DirectAbsDec();
						_localctx.directAbsDecRet.setDirectAbsDec(((DirectAbstractDeclaratorContext)_localctx).d.directAbsDecRet);
						setState(669);
						match(LeftParen);
						setState(673);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 24339736L) != 0) || _la==Identifier) {
							{
							setState(670);
							((DirectAbstractDeclaratorContext)_localctx).p = parameterList();
							_localctx.directAbsDecRet.setParameterList(((DirectAbstractDeclaratorContext)_localctx).p.parameterListRet);
							}
						}

						setState(675);
						match(RightParen);
						}
						break;
					}
					} 
				}
				setState(680);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,57,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitializerContext extends ParserRuleContext {
		public Initializer initializerRet;
		public ExpressionContext e;
		public InitializerListContext i;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LeftBrace() { return getToken(SimpleLangParser.LeftBrace, 0); }
		public TerminalNode RightBrace() { return getToken(SimpleLangParser.RightBrace, 0); }
		public InitializerListContext initializerList() {
			return getRuleContext(InitializerListContext.class,0);
		}
		public TerminalNode Comma() { return getToken(SimpleLangParser.Comma, 0); }
		public InitializerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initializer; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitializer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitializer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitializer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitializerContext initializer() throws RecognitionException {
		InitializerContext _localctx = new InitializerContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_initializer);
		int _la;
		try {
			setState(694);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Sizeof:
			case LeftParen:
			case Plus:
			case PlusPlus:
			case Minus:
			case MinusMinus:
			case Star:
			case And:
			case Not:
			case Tilde:
			case Identifier:
			case Constant:
			case StringLiteral:
				enterOuterAlt(_localctx, 1);
				{
				((InitializerContext)_localctx).initializerRet =  new Initializer();
				setState(682);
				((InitializerContext)_localctx).e = expression(0);
				_localctx.initializerRet.setExpr(((InitializerContext)_localctx).e.exprRet);
				}
				break;
			case LeftBrace:
				enterOuterAlt(_localctx, 2);
				{
				((InitializerContext)_localctx).initializerRet =  new Initializer();
				setState(686);
				match(LeftBrace);
				setState(687);
				((InitializerContext)_localctx).i = initializerList();
				_localctx.initializerRet.setInitializerList(((InitializerContext)_localctx).i.initializerListRet);
				setState(690);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==Comma) {
					{
					setState(689);
					match(Comma);
					}
				}

				setState(692);
				match(RightBrace);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitializerListContext extends ParserRuleContext {
		public InitializerList initializerListRet;
		public DesignationContext d;
		public InitializerContext i;
		public DesignationContext d1;
		public InitializerContext i1;
		public List<InitializerContext> initializer() {
			return getRuleContexts(InitializerContext.class);
		}
		public InitializerContext initializer(int i) {
			return getRuleContext(InitializerContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public List<DesignationContext> designation() {
			return getRuleContexts(DesignationContext.class);
		}
		public DesignationContext designation(int i) {
			return getRuleContext(DesignationContext.class,i);
		}
		public InitializerListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initializerList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterInitializerList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitInitializerList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitInitializerList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitializerListContext initializerList() throws RecognitionException {
		InitializerListContext _localctx = new InitializerListContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_initializerList);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			((InitializerListContext)_localctx).initializerListRet =  new InitializerList();
			setState(700);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LeftBracket || _la==Dot) {
				{
				setState(697);
				((InitializerListContext)_localctx).d = designation();
				_localctx.initializerListRet.addDesignation(((InitializerListContext)_localctx).d.designationRet);
				}
			}

			setState(702);
			((InitializerListContext)_localctx).i = initializer();
			_localctx.initializerListRet.addInitializer(((InitializerListContext)_localctx).i.initializerRet);
			setState(715);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(704);
					match(Comma);
					setState(708);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==LeftBracket || _la==Dot) {
						{
						setState(705);
						((InitializerListContext)_localctx).d1 = designation();
						_localctx.initializerListRet.addDesignation(((InitializerListContext)_localctx).d1.designationRet);
						}
					}

					setState(710);
					((InitializerListContext)_localctx).i1 = initializer();
					_localctx.initializerListRet.addInitializer(((InitializerListContext)_localctx).i1.initializerRet);
					}
					} 
				}
				setState(717);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DesignationContext extends ParserRuleContext {
		public Designation designationRet;
		public DesignatorContext d;
		public TerminalNode Assign() { return getToken(SimpleLangParser.Assign, 0); }
		public List<DesignatorContext> designator() {
			return getRuleContexts(DesignatorContext.class);
		}
		public DesignatorContext designator(int i) {
			return getRuleContext(DesignatorContext.class,i);
		}
		public DesignationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_designation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDesignation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDesignation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDesignation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DesignationContext designation() throws RecognitionException {
		DesignationContext _localctx = new DesignationContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_designation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((DesignationContext)_localctx).designationRet =  new Designation();
			setState(722); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(719);
				((DesignationContext)_localctx).d = designator();
				_localctx.designationRet.addDesignator(((DesignationContext)_localctx).d.designatorRet);
				}
				}
				setState(724); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==LeftBracket || _la==Dot );
			setState(726);
			match(Assign);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DesignatorContext extends ParserRuleContext {
		public Designator designatorRet;
		public ExpressionContext e;
		public Token id;
		public TerminalNode LeftBracket() { return getToken(SimpleLangParser.LeftBracket, 0); }
		public TerminalNode RightBracket() { return getToken(SimpleLangParser.RightBracket, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode Dot() { return getToken(SimpleLangParser.Dot, 0); }
		public TerminalNode Identifier() { return getToken(SimpleLangParser.Identifier, 0); }
		public DesignatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_designator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterDesignator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitDesignator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitDesignator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DesignatorContext designator() throws RecognitionException {
		DesignatorContext _localctx = new DesignatorContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_designator);
		try {
			setState(737);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LeftBracket:
				enterOuterAlt(_localctx, 1);
				{
				((DesignatorContext)_localctx).designatorRet =  new Designator();
				setState(729);
				match(LeftBracket);
				setState(730);
				((DesignatorContext)_localctx).e = expression(0);
				_localctx.designatorRet.setExpr(((DesignatorContext)_localctx).e.exprRet);
				setState(732);
				match(RightBracket);
				}
				break;
			case Dot:
				enterOuterAlt(_localctx, 2);
				{
				setState(734);
				match(Dot);
				setState(735);
				((DesignatorContext)_localctx).id = match(Identifier);
				_localctx.designatorRet.setLine(((DesignatorContext)_localctx).id.getLine());
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public Stmt stmtRet;
		public CompoundStatementContext c;
		public ExpressionStatementContext e;
		public SelectionStatementContext s;
		public IterationStatementContext i;
		public JumpStatementContext j;
		public CompoundStatementContext compoundStatement() {
			return getRuleContext(CompoundStatementContext.class,0);
		}
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public SelectionStatementContext selectionStatement() {
			return getRuleContext(SelectionStatementContext.class,0);
		}
		public IterationStatementContext iterationStatement() {
			return getRuleContext(IterationStatementContext.class,0);
		}
		public JumpStatementContext jumpStatement() {
			return getRuleContext(JumpStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_statement);
		try {
			setState(754);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Colon:
				enterOuterAlt(_localctx, 1);
				{
				setState(739);
				((StatementContext)_localctx).c = compoundStatement();

				         ((StatementContext)_localctx).stmtRet =  ((StatementContext)_localctx).c.compoundStmtRet;
				         _localctx.stmtRet.setLine(((StatementContext)_localctx).c.compoundStmtRet.getLine());
				       
				}
				break;
			case Sizeof:
			case LeftParen:
			case Plus:
			case PlusPlus:
			case Minus:
			case MinusMinus:
			case Star:
			case And:
			case Not:
			case Tilde:
			case Identifier:
			case TAB:
			case Constant:
			case StringLiteral:
				enterOuterAlt(_localctx, 2);
				{
				setState(742);
				((StatementContext)_localctx).e = expressionStatement();

				         ((StatementContext)_localctx).stmtRet =  ((StatementContext)_localctx).e.exprStmtRet;
				         _localctx.stmtRet.setLine(((StatementContext)_localctx).e.exprStmtRet.getLine());
				       
				}
				break;
			case T__0:
			case If:
			case Newline:
			case INDENT_SPACE:
				enterOuterAlt(_localctx, 3);
				{
				setState(745);
				((StatementContext)_localctx).s = selectionStatement();

				         ((StatementContext)_localctx).stmtRet =  ((StatementContext)_localctx).s.selectionStmtRet;
				         _localctx.stmtRet.setLine(((StatementContext)_localctx).s.selectionStmtRet.getLine());
				       
				}
				break;
			case Do:
			case For:
			case While:
				enterOuterAlt(_localctx, 4);
				{
				setState(748);
				((StatementContext)_localctx).i = iterationStatement();

				         ((StatementContext)_localctx).stmtRet =  ((StatementContext)_localctx).i.iterStmtRet;
				         _localctx.stmtRet.setLine(((StatementContext)_localctx).i.iterStmtRet.getLine());
				       
				}
				break;
			case Break:
			case Continue:
			case Return:
				enterOuterAlt(_localctx, 5);
				{
				setState(751);
				((StatementContext)_localctx).j = jumpStatement();

				         ((StatementContext)_localctx).stmtRet =  ((StatementContext)_localctx).j.jumpStmtRet;
				         _localctx.stmtRet.setLine(((StatementContext)_localctx).j.jumpStmtRet.getLine());
				       
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CompoundStatementContext extends ParserRuleContext {
		public CompoundStmt compoundStmtRet;
		public Token c;
		public BlockItemContext b;
		public TerminalNode Colon() { return getToken(SimpleLangParser.Colon, 0); }
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public List<BlockItemContext> blockItem() {
			return getRuleContexts(BlockItemContext.class);
		}
		public BlockItemContext blockItem(int i) {
			return getRuleContext(BlockItemContext.class,i);
		}
		public List<TerminalNode> TAB() { return getTokens(SimpleLangParser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(SimpleLangParser.TAB, i);
		}
		public List<TerminalNode> INDENT_SPACE() { return getTokens(SimpleLangParser.INDENT_SPACE); }
		public TerminalNode INDENT_SPACE(int i) {
			return getToken(SimpleLangParser.INDENT_SPACE, i);
		}
		public CompoundStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compoundStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterCompoundStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitCompoundStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitCompoundStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompoundStatementContext compoundStatement() throws RecognitionException {
		CompoundStatementContext _localctx = new CompoundStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_compoundStatement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			((CompoundStatementContext)_localctx).compoundStmtRet =  new CompoundStmt();
			setState(757);
			((CompoundStatementContext)_localctx).c = match(Colon);
			setState(761);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,66,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(758);
					match(Newline);
					}
					} 
				}
				setState(763);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,66,_ctx);
			}
			{
			setState(789); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(789);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
					case 1:
						{
						setState(764);
						((CompoundStatementContext)_localctx).b = blockItem();
						_localctx.compoundStmtRet.addBlockItem(((CompoundStatementContext)_localctx).b.blockItemRet);
						     _localctx.compoundStmtRet.setLine(((CompoundStatementContext)_localctx).c.getLine());
						     
						setState(774);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,68,_ctx);
						while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
							if ( _alt==1 ) {
								{
								{
								setState(767); 
								_errHandler.sync(this);
								_la = _input.LA(1);
								do {
									{
									{
									setState(766);
									match(INDENT_SPACE);
									}
									}
									setState(769); 
									_errHandler.sync(this);
									_la = _input.LA(1);
								} while ( _la==INDENT_SPACE );
								setState(771);
								match(Newline);
								}
								} 
							}
							setState(776);
							_errHandler.sync(this);
							_alt = getInterpreter().adaptivePredict(_input,68,_ctx);
						}
						}
						break;
					case 2:
						{
						setState(787);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case Newline:
							{
							setState(778); 
							_errHandler.sync(this);
							_alt = 1;
							do {
								switch (_alt) {
								case 1:
									{
									{
									setState(777);
									match(Newline);
									}
									}
									break;
								default:
									throw new NoViableAltException(this);
								}
								setState(780); 
								_errHandler.sync(this);
								_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
							} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
							}
							break;
						case TAB:
							{
							setState(783); 
							_errHandler.sync(this);
							_alt = 1;
							do {
								switch (_alt) {
								case 1:
									{
									{
									setState(782);
									match(TAB);
									}
									}
									break;
								default:
									throw new NoViableAltException(this);
								}
								setState(785); 
								_errHandler.sync(this);
								_alt = getInterpreter().adaptivePredict(_input,70,_ctx);
							} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						}
						break;
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(791); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,73,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockItemContext extends ParserRuleContext {
		public BlockItem blockItemRet;
		public Token t;
		public StatementContext s;
		public DeclarationContext d;
		public TerminalNode TAB() { return getToken(SimpleLangParser.TAB, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public BlockItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_blockItem; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterBlockItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitBlockItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitBlockItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockItemContext blockItem() throws RecognitionException {
		BlockItemContext _localctx = new BlockItemContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_blockItem);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			 ((BlockItemContext)_localctx).blockItemRet =  new BlockItem(); 
			setState(808);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,75,_ctx) ) {
			case 1:
				{
				setState(794);
				((BlockItemContext)_localctx).t = match(TAB);
				setState(795);
				((BlockItemContext)_localctx).s = statement();
				setState(799);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(796);
						match(Newline);
						}
						} 
					}
					setState(801);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,74,_ctx);
				}

				        _localctx.blockItemRet.setIndent(Integer.parseInt(((BlockItemContext)_localctx).t.getText()));
				        _localctx.blockItemRet.setStmt(((BlockItemContext)_localctx).s.stmtRet);
				        _localctx.blockItemRet.setLine(((BlockItemContext)_localctx).s.stmtRet.getLine());
				      
				}
				break;
			case 2:
				{
				setState(804);
				((BlockItemContext)_localctx).t = match(TAB);
				setState(805);
				((BlockItemContext)_localctx).d = declaration();

				        _localctx.blockItemRet.setIndent(Integer.parseInt(((BlockItemContext)_localctx).t.getText()));
				        _localctx.blockItemRet.setDeclaration(((BlockItemContext)_localctx).d.declarationRet);
				        _localctx.blockItemRet.setLine(((BlockItemContext)_localctx).d.declarationRet.getLine());
				      
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExprStmt exprStmtRet;
		public ExpressionContext e;
		public List<TerminalNode> TAB() { return getTokens(SimpleLangParser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(SimpleLangParser.TAB, i);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterExpressionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitExpressionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitExpressionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_expressionStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ExpressionStatementContext)_localctx).exprStmtRet =  new ExprStmt();
			setState(814);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TAB) {
				{
				{
				setState(811);
				match(TAB);
				}
				}
				setState(816);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			{
			setState(817);
			((ExpressionStatementContext)_localctx).e = expression(0);
			_localctx.exprStmtRet.setExpr(((ExpressionStatementContext)_localctx).e.exprRet);
			    _localctx.exprStmtRet.setLine(((ExpressionStatementContext)_localctx).e.exprRet.getLine());
			    
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectionStatementContext extends ParserRuleContext {
		public SelectionStmt selectionStmtRet;
		public Token i;
		public ExpressionContext e;
		public CompoundStatementContext s;
		public Token el;
		public StatementContext es;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TerminalNode If() { return getToken(SimpleLangParser.If, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public CompoundStatementContext compoundStatement() {
			return getRuleContext(CompoundStatementContext.class,0);
		}
		public List<TerminalNode> INDENT_SPACE() { return getTokens(SimpleLangParser.INDENT_SPACE); }
		public TerminalNode INDENT_SPACE(int i) {
			return getToken(SimpleLangParser.INDENT_SPACE, i);
		}
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public TerminalNode Else() { return getToken(SimpleLangParser.Else, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public List<TerminalNode> TAB() { return getTokens(SimpleLangParser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(SimpleLangParser.TAB, i);
		}
		public SelectionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectionStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterSelectionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitSelectionStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitSelectionStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectionStatementContext selectionStatement() throws RecognitionException {
		SelectionStatementContext _localctx = new SelectionStatementContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_selectionStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(823);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0 || _la==Newline || _la==INDENT_SPACE) {
				{
				{
				setState(820);
				_la = _input.LA(1);
				if ( !(_la==T__0 || _la==Newline || _la==INDENT_SPACE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(825);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(826);
			((SelectionStatementContext)_localctx).i = match(If);
			setState(827);
			match(LeftParen);
			setState(828);
			((SelectionStatementContext)_localctx).e = expression(0);
			setState(829);
			match(RightParen);
			setState(830);
			((SelectionStatementContext)_localctx).s = compoundStatement();
			((SelectionStatementContext)_localctx).selectionStmtRet =  new SelectionStmt(((SelectionStatementContext)_localctx).e.exprRet, ((SelectionStatementContext)_localctx).s.compoundStmtRet);
			_localctx.selectionStmtRet.setLine(((SelectionStatementContext)_localctx).i.getLine());
			setState(843);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,79,_ctx) ) {
			case 1:
				{
				setState(836);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==TAB) {
					{
					{
					setState(833);
					match(TAB);
					}
					}
					setState(838);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(839);
				((SelectionStatementContext)_localctx).el = match(Else);
				setState(840);
				((SelectionStatementContext)_localctx).es = statement();
				_localctx.selectionStmtRet.setElseStmt(((SelectionStatementContext)_localctx).es.stmtRet); {_localctx.selectionStmtRet.setElseLine(((SelectionStatementContext)_localctx).el.getLine());}
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IterationStatementContext extends ParserRuleContext {
		public IterStmt iterStmtRet;
		public Token w;
		public ExpressionContext e;
		public StatementContext s;
		public StatementContext s1;
		public ExpressionContext e1;
		public Token f2;
		public ForConditionContext f;
		public StatementContext s2;
		public TerminalNode LeftParen() { return getToken(SimpleLangParser.LeftParen, 0); }
		public TerminalNode RightParen() { return getToken(SimpleLangParser.RightParen, 0); }
		public TerminalNode While() { return getToken(SimpleLangParser.While, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode Do() { return getToken(SimpleLangParser.Do, 0); }
		public TerminalNode For() { return getToken(SimpleLangParser.For, 0); }
		public ForConditionContext forCondition() {
			return getRuleContext(ForConditionContext.class,0);
		}
		public IterationStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iterationStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterIterationStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitIterationStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitIterationStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IterationStatementContext iterationStatement() throws RecognitionException {
		IterationStatementContext _localctx = new IterationStatementContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_iterationStatement);
		try {
			setState(867);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case While:
				enterOuterAlt(_localctx, 1);
				{
				setState(845);
				((IterationStatementContext)_localctx).w = match(While);
				setState(846);
				match(LeftParen);
				setState(847);
				((IterationStatementContext)_localctx).e = expression(0);
				setState(848);
				match(RightParen);
				setState(849);
				((IterationStatementContext)_localctx).s = statement();

				        ((IterationStatementContext)_localctx).iterStmtRet =  new IterStmt();
				        _localctx.iterStmtRet.setExpr(((IterationStatementContext)_localctx).e.exprRet);
				        _localctx.iterStmtRet.setStmt(((IterationStatementContext)_localctx).s.stmtRet);
				        _localctx.iterStmtRet.setLine(((IterationStatementContext)_localctx).w.getLine());
				        _localctx.iterStmtRet.setType((((IterationStatementContext)_localctx).w!=null?((IterationStatementContext)_localctx).w.getText():null));
				     
				}
				break;
			case Do:
				enterOuterAlt(_localctx, 2);
				{
				setState(852);
				match(Do);
				setState(853);
				((IterationStatementContext)_localctx).s1 = statement();
				setState(854);
				((IterationStatementContext)_localctx).w = match(While);
				setState(855);
				match(LeftParen);
				setState(856);
				((IterationStatementContext)_localctx).e1 = expression(0);
				setState(857);
				match(RightParen);

				            ((IterationStatementContext)_localctx).iterStmtRet =  new IterStmt();
				            _localctx.iterStmtRet.setExpr(((IterationStatementContext)_localctx).e1.exprRet);
				            _localctx.iterStmtRet.setStmt(((IterationStatementContext)_localctx).s1.stmtRet);
				            _localctx.iterStmtRet.setLine(((IterationStatementContext)_localctx).w.getLine());
				            _localctx.iterStmtRet.setType((((IterationStatementContext)_localctx).w!=null?((IterationStatementContext)_localctx).w.getText():null));
				         
				}
				break;
			case For:
				enterOuterAlt(_localctx, 3);
				{
				setState(860);
				((IterationStatementContext)_localctx).f2 = match(For);
				setState(861);
				match(LeftParen);
				setState(862);
				((IterationStatementContext)_localctx).f = forCondition();
				setState(863);
				match(RightParen);
				setState(864);
				((IterationStatementContext)_localctx).s2 = statement();

				            ((IterationStatementContext)_localctx).iterStmtRet =  new IterStmt();
				            _localctx.iterStmtRet.setForCondition(((IterationStatementContext)_localctx).f.forConditionRet);
				            _localctx.iterStmtRet.setStmt(((IterationStatementContext)_localctx).s2.stmtRet);
				            _localctx.iterStmtRet.setLine(((IterationStatementContext)_localctx).f2.getLine());
				            _localctx.iterStmtRet.setType((((IterationStatementContext)_localctx).f2!=null?((IterationStatementContext)_localctx).f2.getText():null));
				         
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForConditionContext extends ParserRuleContext {
		public ForCondition forConditionRet;
		public ForDeclarationContext fd;
		public ExpressionContext e;
		public ForExpressionContext fe1;
		public ForExpressionContext fe2;
		public List<TerminalNode> Semi() { return getTokens(SimpleLangParser.Semi); }
		public TerminalNode Semi(int i) {
			return getToken(SimpleLangParser.Semi, i);
		}
		public ForDeclarationContext forDeclaration() {
			return getRuleContext(ForDeclarationContext.class,0);
		}
		public List<ForExpressionContext> forExpression() {
			return getRuleContexts(ForExpressionContext.class);
		}
		public ForExpressionContext forExpression(int i) {
			return getRuleContext(ForExpressionContext.class,i);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForConditionContext forCondition() throws RecognitionException {
		ForConditionContext _localctx = new ForConditionContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_forCondition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ForConditionContext)_localctx).forConditionRet =  new ForCondition();
			setState(878);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,82,_ctx) ) {
			case 1:
				{
				setState(870);
				((ForConditionContext)_localctx).fd = forDeclaration();
				_localctx.forConditionRet.setForDec(((ForConditionContext)_localctx).fd.forDecRet);
				}
				break;
			case 2:
				{
				setState(876);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
					{
					setState(873);
					((ForConditionContext)_localctx).e = expression(0);
					_localctx.forConditionRet.setExpr(((ForConditionContext)_localctx).e.exprRet);
					}
				}

				}
				break;
			}
			setState(880);
			match(Semi);
			setState(884);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
				{
				setState(881);
				((ForConditionContext)_localctx).fe1 = forExpression();
				_localctx.forConditionRet.setForExpr1(((ForConditionContext)_localctx).fe1.forExprRet);
				}
			}

			setState(886);
			match(Semi);
			setState(890);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
				{
				setState(887);
				((ForConditionContext)_localctx).fe2 = forExpression();
				_localctx.forConditionRet.setForExpr1(((ForConditionContext)_localctx).fe2.forExprRet);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForDeclarationContext extends ParserRuleContext {
		public ForDec forDecRet;
		public DeclarationSpecifiersContext d;
		public InitDeclaratorListContext i;
		public DeclarationSpecifiersContext declarationSpecifiers() {
			return getRuleContext(DeclarationSpecifiersContext.class,0);
		}
		public InitDeclaratorListContext initDeclaratorList() {
			return getRuleContext(InitDeclaratorListContext.class,0);
		}
		public ForDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForDeclarationContext forDeclaration() throws RecognitionException {
		ForDeclarationContext _localctx = new ForDeclarationContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_forDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(892);
			((ForDeclarationContext)_localctx).d = declarationSpecifiers();
			((ForDeclarationContext)_localctx).forDecRet =  new ForDec(((ForDeclarationContext)_localctx).d.declarationSpecifiersRet);
			setState(897);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 25)) & ~0x3f) == 0 && ((1L << (_la - 25)) & 35184372154369L) != 0)) {
				{
				setState(894);
				((ForDeclarationContext)_localctx).i = initDeclaratorList();
				_localctx.forDecRet.setInitDecList(((ForDeclarationContext)_localctx).i.initDeclaratorListRet);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForExpressionContext extends ParserRuleContext {
		public ForExpr forExprRet;
		public ExpressionContext e;
		public ExpressionContext a;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> Comma() { return getTokens(SimpleLangParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(SimpleLangParser.Comma, i);
		}
		public ForExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterForExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitForExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitForExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForExpressionContext forExpression() throws RecognitionException {
		ForExpressionContext _localctx = new ForExpressionContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_forExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(899);
			((ForExpressionContext)_localctx).e = expression(0);
			((ForExpressionContext)_localctx).forExprRet =  new ForExpr(((ForExpressionContext)_localctx).e.exprRet);
			setState(907);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Comma) {
				{
				{
				setState(901);
				match(Comma);
				setState(902);
				((ForExpressionContext)_localctx).a = expression(0);
				_localctx.forExprRet.addExpr(((ForExpressionContext)_localctx).a.exprRet);
				}
				}
				setState(909);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JumpStatementContext extends ParserRuleContext {
		public JumpStmt jumpStmtRet;
		public Token c;
		public Token b;
		public Token r;
		public ExpressionContext e;
		public TerminalNode Continue() { return getToken(SimpleLangParser.Continue, 0); }
		public TerminalNode Break() { return getToken(SimpleLangParser.Break, 0); }
		public TerminalNode Return() { return getToken(SimpleLangParser.Return, 0); }
		public List<TerminalNode> Newline() { return getTokens(SimpleLangParser.Newline); }
		public TerminalNode Newline(int i) {
			return getToken(SimpleLangParser.Newline, i);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public JumpStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jumpStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).enterJumpStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SimpleLangListener ) ((SimpleLangListener)listener).exitJumpStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SimpleLangVisitor ) return ((SimpleLangVisitor<? extends T>)visitor).visitJumpStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JumpStatementContext jumpStatement() throws RecognitionException {
		JumpStatementContext _localctx = new JumpStatementContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_jumpStatement);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			((JumpStatementContext)_localctx).jumpStmtRet =  new JumpStmt();
			setState(937);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case Continue:
				{
				{
				setState(911);
				((JumpStatementContext)_localctx).c = match(Continue);
				setState(913); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(912);
						match(Newline);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(915); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,87,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				 _localctx.jumpStmtRet.setLine(((JumpStatementContext)_localctx).c.getLine()); 
				}
				}
				break;
			case Break:
				{
				{
				setState(918);
				((JumpStatementContext)_localctx).b = match(Break);
				setState(920); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(919);
						match(Newline);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(922); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,88,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				 _localctx.jumpStmtRet.setLine(((JumpStatementContext)_localctx).b.getLine()); 
				}
				}
				break;
			case Return:
				{
				{
				setState(925);
				((JumpStatementContext)_localctx).r = match(Return);
				 _localctx.jumpStmtRet.setLine(((JumpStatementContext)_localctx).r.getLine()); 
				setState(930);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 18)) & ~0x3f) == 0 && ((1L << (_la - 18)) & 94575598700593281L) != 0)) {
					{
					setState(927);
					((JumpStatementContext)_localctx).e = expression(0);
					 _localctx.jumpStmtRet.setReturnExpr(((JumpStatementContext)_localctx).e.exprRet); 
					}
				}

				setState(933); 
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
					case 1:
						{
						{
						setState(932);
						match(Newline);
						}
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					setState(935); 
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,90,_ctx);
				} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 5:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 18:
			return directDeclarator_sempred((DirectDeclaratorContext)_localctx, predIndex);
		case 25:
			return directAbstractDeclarator_sempred((DirectAbstractDeclaratorContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 13);
		case 1:
			return precpred(_ctx, 12);
		case 2:
			return precpred(_ctx, 11);
		case 3:
			return precpred(_ctx, 10);
		case 4:
			return precpred(_ctx, 9);
		case 5:
			return precpred(_ctx, 8);
		case 6:
			return precpred(_ctx, 7);
		case 7:
			return precpred(_ctx, 6);
		case 8:
			return precpred(_ctx, 5);
		case 9:
			return precpred(_ctx, 4);
		case 10:
			return precpred(_ctx, 3);
		case 11:
			return precpred(_ctx, 2);
		case 12:
			return precpred(_ctx, 20);
		case 13:
			return precpred(_ctx, 19);
		case 14:
			return precpred(_ctx, 18);
		case 15:
			return precpred(_ctx, 17);
		case 16:
			return precpred(_ctx, 16);
		case 17:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean directDeclarator_sempred(DirectDeclaratorContext _localctx, int predIndex) {
		switch (predIndex) {
		case 18:
			return precpred(_ctx, 2);
		case 19:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean directAbstractDeclarator_sempred(DirectAbstractDeclaratorContext _localctx, int predIndex) {
		switch (predIndex) {
		case 20:
			return precpred(_ctx, 2);
		case 21:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001S\u03ac\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0003\u0000U\b\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004"+
		"\u0001]\b\u0001\u000b\u0001\f\u0001^\u0001\u0002\u0005\u0002b\b\u0002"+
		"\n\u0002\f\u0002e\t\u0002\u0001\u0002\u0001\u0002\u0005\u0002i\b\u0002"+
		"\n\u0002\f\u0002l\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002"+
		"q\b\u0002\n\u0002\f\u0002t\t\u0002\u0001\u0002\u0001\u0002\u0005\u0002"+
		"x\b\u0002\n\u0002\f\u0002{\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0003\u0002\u0081\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0003\u0003\u0087\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u0003\u008e\b\u0003\u0001\u0003\u0005\u0003"+
		"\u0091\b\u0003\n\u0003\f\u0003\u0094\t\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0005\u0004\u00a0\b\u0004\n\u0004\f\u0004\u00a3\t\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00ba\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0005\u0005\u00c5\b\u0005\n\u0005\f\u0005\u00c8"+
		"\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0004"+
		"\u0005\u00cf\b\u0005\u000b\u0005\f\u0005\u00d0\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00df\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005\u00ed\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00f6\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0004\u0005"+
		"\u015e\b\u0005\u000b\u0005\f\u0005\u015f\u0005\u0005\u0162\b\u0005\n\u0005"+
		"\f\u0005\u0165\t\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0005\u0006\u016d\b\u0006\n\u0006\f\u0006\u0170"+
		"\t\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0003\u0007\u017e\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0003\b\u018f\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u01a7"+
		"\b\t\u0001\n\u0005\n\u01aa\b\n\n\n\f\n\u01ad\t\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0003\n\u01b4\b\n\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u01be"+
		"\b\u000b\n\u000b\f\u000b\u01c1\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u01cd\b\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005\r\u01d5\b\r\n\r\f\r\u01d8"+
		"\t\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0003\u000e\u01e0\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u01f8\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0005\u0010\u01fe\b\u0010\n\u0010\f\u0010\u0201\t\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0003\u0010\u0206\b\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0003\u0011\u020c\b\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012\u0219\b\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u0221\b\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u022d\b\u0012\u0001\u0012\u0005\u0012\u0230\b\u0012\n\u0012\f\u0012\u0233"+
		"\t\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0004\u0013\u0238\b\u0013"+
		"\u000b\u0013\f\u0013\u0239\u0003\u0013\u023c\b\u0013\u0004\u0013\u023e"+
		"\b\u0013\u000b\u0013\f\u0013\u023f\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u0248\b\u0014\n\u0014"+
		"\f\u0014\u024b\t\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0255\b\u0015"+
		"\u0003\u0015\u0257\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0005\u0016\u025e\b\u0016\n\u0016\f\u0016\u0261\t\u0016\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u0268"+
		"\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u0272\b\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0003\u0018\u0277\b\u0018\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u027f\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u028a\b\u0019\u0003\u0019\u028c"+
		"\b\u0019\u0001\u0019\u0003\u0019\u028f\b\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019"+
		"\u0298\b\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u02a2\b\u0019\u0001\u0019"+
		"\u0005\u0019\u02a5\b\u0019\n\u0019\f\u0019\u02a8\t\u0019\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0003\u001a\u02b3\b\u001a\u0001\u001a\u0001\u001a\u0003"+
		"\u001a\u02b7\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003"+
		"\u001b\u02bd\b\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0003\u001b\u02c5\b\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0005\u001b\u02ca\b\u001b\n\u001b\f\u001b\u02cd\t\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0004\u001c\u02d3\b\u001c\u000b\u001c"+
		"\f\u001c\u02d4\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0003\u001d\u02e2\b\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0003\u001e"+
		"\u02f3\b\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f\u02f8\b"+
		"\u001f\n\u001f\f\u001f\u02fb\t\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0004\u001f\u0300\b\u001f\u000b\u001f\f\u001f\u0301\u0001\u001f\u0005"+
		"\u001f\u0305\b\u001f\n\u001f\f\u001f\u0308\t\u001f\u0001\u001f\u0004\u001f"+
		"\u030b\b\u001f\u000b\u001f\f\u001f\u030c\u0001\u001f\u0004\u001f\u0310"+
		"\b\u001f\u000b\u001f\f\u001f\u0311\u0003\u001f\u0314\b\u001f\u0004\u001f"+
		"\u0316\b\u001f\u000b\u001f\f\u001f\u0317\u0001 \u0001 \u0001 \u0001 \u0005"+
		" \u031e\b \n \f \u0321\t \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0003"+
		" \u0329\b \u0001!\u0001!\u0005!\u032d\b!\n!\f!\u0330\t!\u0001!\u0001!"+
		"\u0001!\u0001\"\u0005\"\u0336\b\"\n\"\f\"\u0339\t\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0005\"\u0343\b\"\n\"\f\"\u0346"+
		"\t\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u034c\b\"\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003"+
		"#\u0364\b#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u036d"+
		"\b$\u0003$\u036f\b$\u0001$\u0001$\u0001$\u0001$\u0003$\u0375\b$\u0001"+
		"$\u0001$\u0001$\u0001$\u0003$\u037b\b$\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0003%\u0382\b%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0005&\u038a"+
		"\b&\n&\f&\u038d\t&\u0001\'\u0001\'\u0001\'\u0004\'\u0392\b\'\u000b\'\f"+
		"\'\u0393\u0001\'\u0001\'\u0001\'\u0004\'\u0399\b\'\u000b\'\f\'\u039a\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u03a3\b\'\u0001\'\u0004"+
		"\'\u03a6\b\'\u000b\'\f\'\u03a7\u0003\'\u03aa\b\'\u0001\'\u0000\u0003\n"+
		"$2(\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLN\u0000\u0007\u0003\u0000\u0001"+
		"\u0001NNQQ\u0002\u0000NNSS\u0001\u0000)+\u0002\u0000%%\'\'\u0001\u0000"+
		"#$\u0001\u0000\u001f\"\u0001\u0000BC\u041a\u0000P\u0001\u0000\u0000\u0000"+
		"\u0002X\u0001\u0000\u0000\u0000\u0004\u0080\u0001\u0000\u0000\u0000\u0006"+
		"\u0082\u0001\u0000\u0000\u0000\b\u0099\u0001\u0000\u0000\u0000\n\u00f5"+
		"\u0001\u0000\u0000\u0000\f\u0166\u0001\u0000\u0000\u0000\u000e\u017d\u0001"+
		"\u0000\u0000\u0000\u0010\u018e\u0001\u0000\u0000\u0000\u0012\u01a6\u0001"+
		"\u0000\u0000\u0000\u0014\u01ab\u0001\u0000\u0000\u0000\u0016\u01b7\u0001"+
		"\u0000\u0000\u0000\u0018\u01cc\u0001\u0000\u0000\u0000\u001a\u01ce\u0001"+
		"\u0000\u0000\u0000\u001c\u01d9\u0001\u0000\u0000\u0000\u001e\u01f7\u0001"+
		"\u0000\u0000\u0000 \u01f9\u0001\u0000\u0000\u0000\"\u0207\u0001\u0000"+
		"\u0000\u0000$\u0218\u0001\u0000\u0000\u0000&\u0234\u0001\u0000\u0000\u0000"+
		"(\u0241\u0001\u0000\u0000\u0000*\u024c\u0001\u0000\u0000\u0000,\u0258"+
		"\u0001\u0000\u0000\u0000.\u0262\u0001\u0000\u0000\u00000\u0276\u0001\u0000"+
		"\u0000\u00002\u028e\u0001\u0000\u0000\u00004\u02b6\u0001\u0000\u0000\u0000"+
		"6\u02b8\u0001\u0000\u0000\u00008\u02ce\u0001\u0000\u0000\u0000:\u02e1"+
		"\u0001\u0000\u0000\u0000<\u02f2\u0001\u0000\u0000\u0000>\u02f4\u0001\u0000"+
		"\u0000\u0000@\u0319\u0001\u0000\u0000\u0000B\u032a\u0001\u0000\u0000\u0000"+
		"D\u0337\u0001\u0000\u0000\u0000F\u0363\u0001\u0000\u0000\u0000H\u0365"+
		"\u0001\u0000\u0000\u0000J\u037c\u0001\u0000\u0000\u0000L\u0383\u0001\u0000"+
		"\u0000\u0000N\u038e\u0001\u0000\u0000\u0000PT\u0006\u0000\uffff\uffff"+
		"\u0000QR\u0003\u0002\u0001\u0000RS\u0006\u0000\uffff\uffff\u0000SU\u0001"+
		"\u0000\u0000\u0000TQ\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000"+
		"UV\u0001\u0000\u0000\u0000VW\u0005\u0000\u0000\u0001W\u0001\u0001\u0000"+
		"\u0000\u0000X\\\u0006\u0001\uffff\uffff\u0000YZ\u0003\u0004\u0002\u0000"+
		"Z[\u0006\u0001\uffff\uffff\u0000[]\u0001\u0000\u0000\u0000\\Y\u0001\u0000"+
		"\u0000\u0000]^\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000^_\u0001"+
		"\u0000\u0000\u0000_\u0003\u0001\u0000\u0000\u0000`b\u0007\u0000\u0000"+
		"\u0000a`\u0001\u0000\u0000\u0000be\u0001\u0000\u0000\u0000ca\u0001\u0000"+
		"\u0000\u0000cd\u0001\u0000\u0000\u0000df\u0001\u0000\u0000\u0000ec\u0001"+
		"\u0000\u0000\u0000fj\u0003\u0006\u0003\u0000gi\u0007\u0000\u0000\u0000"+
		"hg\u0001\u0000\u0000\u0000il\u0001\u0000\u0000\u0000jh\u0001\u0000\u0000"+
		"\u0000jk\u0001\u0000\u0000\u0000km\u0001\u0000\u0000\u0000lj\u0001\u0000"+
		"\u0000\u0000mn\u0006\u0002\uffff\uffff\u0000n\u0081\u0001\u0000\u0000"+
		"\u0000oq\u0007\u0000\u0000\u0000po\u0001\u0000\u0000\u0000qt\u0001\u0000"+
		"\u0000\u0000rp\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000su\u0001"+
		"\u0000\u0000\u0000tr\u0001\u0000\u0000\u0000uy\u0003\u0014\n\u0000vx\u0007"+
		"\u0000\u0000\u0000wv\u0001\u0000\u0000\u0000x{\u0001\u0000\u0000\u0000"+
		"yw\u0001\u0000\u0000\u0000yz\u0001\u0000\u0000\u0000z|\u0001\u0000\u0000"+
		"\u0000{y\u0001\u0000\u0000\u0000|}\u0006\u0002\uffff\uffff\u0000}\u0081"+
		"\u0001\u0000\u0000\u0000~\u007f\u0006\u0002\uffff\uffff\u0000\u007f\u0081"+
		"\u00055\u0000\u0000\u0080c\u0001\u0000\u0000\u0000\u0080r\u0001\u0000"+
		"\u0000\u0000\u0080~\u0001\u0000\u0000\u0000\u0081\u0005\u0001\u0000\u0000"+
		"\u0000\u0082\u0086\u0006\u0003\uffff\uffff\u0000\u0083\u0084\u0003\u0016"+
		"\u000b\u0000\u0084\u0085\u0006\u0003\uffff\uffff\u0000\u0085\u0087\u0001"+
		"\u0000\u0000\u0000\u0086\u0083\u0001\u0000\u0000\u0000\u0086\u0087\u0001"+
		"\u0000\u0000\u0000\u0087\u0088\u0001\u0000\u0000\u0000\u0088\u0089\u0003"+
		"\"\u0011\u0000\u0089\u008d\u0006\u0003\uffff\uffff\u0000\u008a\u008b\u0003"+
		"\b\u0004\u0000\u008b\u008c\u0006\u0003\uffff\uffff\u0000\u008c\u008e\u0001"+
		"\u0000\u0000\u0000\u008d\u008a\u0001\u0000\u0000\u0000\u008d\u008e\u0001"+
		"\u0000\u0000\u0000\u008e\u0092\u0001\u0000\u0000\u0000\u008f\u0091\u0007"+
		"\u0001\u0000\u0000\u0090\u008f\u0001\u0000\u0000\u0000\u0091\u0094\u0001"+
		"\u0000\u0000\u0000\u0092\u0090\u0001\u0000\u0000\u0000\u0092\u0093\u0001"+
		"\u0000\u0000\u0000\u0093\u0095\u0001\u0000\u0000\u0000\u0094\u0092\u0001"+
		"\u0000\u0000\u0000\u0095\u0096\u0003>\u001f\u0000\u0096\u0097\u0006\u0003"+
		"\uffff\uffff\u0000\u0097\u0098\u0005\u0006\u0000\u0000\u0098\u0007\u0001"+
		"\u0000\u0000\u0000\u0099\u009a\u0006\u0004\uffff\uffff\u0000\u009a\u009b"+
		"\u0003\u0014\n\u0000\u009b\u00a1\u0006\u0004\uffff\uffff\u0000\u009c\u009d"+
		"\u0003\u0014\n\u0000\u009d\u009e\u0006\u0004\uffff\uffff\u0000\u009e\u00a0"+
		"\u0001\u0000\u0000\u0000\u009f\u009c\u0001\u0000\u0000\u0000\u00a0\u00a3"+
		"\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000\u0000\u00a1\u00a2"+
		"\u0001\u0000\u0000\u0000\u00a2\t\u0001\u0000\u0000\u0000\u00a3\u00a1\u0001"+
		"\u0000\u0000\u0000\u00a4\u00a5\u0006\u0005\uffff\uffff\u0000\u00a5\u00a6"+
		"\u0005F\u0000\u0000\u00a6\u00f6\u0006\u0005\uffff\uffff\u0000\u00a7\u00a8"+
		"\u0005H\u0000\u0000\u00a8\u00f6\u0006\u0005\uffff\uffff\u0000\u00a9\u00aa"+
		"\u0005H\u0000\u0000\u00aa\u00f6\u0006\u0005\uffff\uffff\u0000\u00ab\u00ac"+
		"\u0005J\u0000\u0000\u00ac\u00f6\u0006\u0005\uffff\uffff\u0000\u00ad\u00ae"+
		"\u0005\u0019\u0000\u0000\u00ae\u00af\u0003\n\u0005\u0000\u00af\u00b0\u0006"+
		"\u0005\uffff\uffff\u0000\u00b0\u00b1\u0005\u001a\u0000\u0000\u00b1\u00f6"+
		"\u0001\u0000\u0000\u0000\u00b2\u00b3\u0005\u0019\u0000\u0000\u00b3\u00b4"+
		"\u0003.\u0017\u0000\u00b4\u00b5\u0005\u001a\u0000\u0000\u00b5\u00b6\u0005"+
		"\u001d\u0000\u0000\u00b6\u00b7\u00036\u001b\u0000\u00b7\u00b9\u0006\u0005"+
		"\uffff\uffff\u0000\u00b8\u00ba\u00056\u0000\u0000\u00b9\u00b8\u0001\u0000"+
		"\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0005\u001e\u0000\u0000\u00bc\u00f6\u0001\u0000"+
		"\u0000\u0000\u00bd\u00c6\u0006\u0005\uffff\uffff\u0000\u00be\u00bf\u0005"+
		"&\u0000\u0000\u00bf\u00c5\u0006\u0005\uffff\uffff\u0000\u00c0\u00c1\u0005"+
		"(\u0000\u0000\u00c1\u00c5\u0006\u0005\uffff\uffff\u0000\u00c2\u00c3\u0005"+
		"\u0012\u0000\u0000\u00c3\u00c5\u0006\u0005\uffff\uffff\u0000\u00c4\u00be"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c0\u0001\u0000\u0000\u0000\u00c4\u00c2"+
		"\u0001\u0000\u0000\u0000\u00c5\u00c8\u0001\u0000\u0000\u0000\u00c6\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00ec"+
		"\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c9\u00ca"+
		"\u0005F\u0000\u0000\u00ca\u00ed\u0006\u0005\uffff\uffff\u0000\u00cb\u00cc"+
		"\u0005H\u0000\u0000\u00cc\u00ed\u0006\u0005\uffff\uffff\u0000\u00cd\u00cf"+
		"\u0005J\u0000\u0000\u00ce\u00cd\u0001\u0000\u0000\u0000\u00cf\u00d0\u0001"+
		"\u0000\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001"+
		"\u0000\u0000\u0000\u00d1\u00ed\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005"+
		"\u0019\u0000\u0000\u00d3\u00d4\u0003\n\u0005\u0000\u00d4\u00d5\u0005\u001a"+
		"\u0000\u0000\u00d5\u00d6\u0006\u0005\uffff\uffff\u0000\u00d6\u00ed\u0001"+
		"\u0000\u0000\u0000\u00d7\u00d8\u0005\u0019\u0000\u0000\u00d8\u00d9\u0003"+
		".\u0017\u0000\u00d9\u00da\u0005\u001a\u0000\u0000\u00da\u00db\u0005\u001d"+
		"\u0000\u0000\u00db\u00dc\u00036\u001b\u0000\u00dc\u00de\u0006\u0005\uffff"+
		"\uffff\u0000\u00dd\u00df\u00056\u0000\u0000\u00de\u00dd\u0001\u0000\u0000"+
		"\u0000\u00de\u00df\u0001\u0000\u0000\u0000\u00df\u00e0\u0001\u0000\u0000"+
		"\u0000\u00e0\u00e1\u0005\u001e\u0000\u0000\u00e1\u00ed\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e3\u0003\u000e\u0007\u0000\u00e3\u00e4\u0003\u0010\b\u0000"+
		"\u00e4\u00e5\u0006\u0005\uffff\uffff\u0000\u00e5\u00ed\u0001\u0000\u0000"+
		"\u0000\u00e6\u00e7\u0005\u0012\u0000\u0000\u00e7\u00e8\u0005\u0019\u0000"+
		"\u0000\u00e8\u00e9\u0003.\u0017\u0000\u00e9\u00ea\u0006\u0005\uffff\uffff"+
		"\u0000\u00ea\u00eb\u0005\u001a\u0000\u0000\u00eb\u00ed\u0001\u0000\u0000"+
		"\u0000\u00ec\u00c9\u0001\u0000\u0000\u0000\u00ec\u00cb\u0001\u0000\u0000"+
		"\u0000\u00ec\u00ce\u0001\u0000\u0000\u0000\u00ec\u00d2\u0001\u0000\u0000"+
		"\u0000\u00ec\u00d7\u0001\u0000\u0000\u0000\u00ec\u00e2\u0001\u0000\u0000"+
		"\u0000\u00ec\u00e6\u0001\u0000\u0000\u0000\u00ed\u00ee\u0001\u0000\u0000"+
		"\u0000\u00ee\u00f6\u0006\u0005\uffff\uffff\u0000\u00ef\u00f0\u0005\u0019"+
		"\u0000\u0000\u00f0\u00f1\u0003.\u0017\u0000\u00f1\u00f2\u0005\u001a\u0000"+
		"\u0000\u00f2\u00f3\u0003\u0010\b\u0000\u00f3\u00f4\u0006\u0005\uffff\uffff"+
		"\u0000\u00f4\u00f6\u0001\u0000\u0000\u0000\u00f5\u00a4\u0001\u0000\u0000"+
		"\u0000\u00f5\u00a7\u0001\u0000\u0000\u0000\u00f5\u00a9\u0001\u0000\u0000"+
		"\u0000\u00f5\u00ab\u0001\u0000\u0000\u0000\u00f5\u00ad\u0001\u0000\u0000"+
		"\u0000\u00f5\u00b2\u0001\u0000\u0000\u0000\u00f5\u00bd\u0001\u0000\u0000"+
		"\u0000\u00f5\u00ef\u0001\u0000\u0000\u0000\u00f6\u0163\u0001\u0000\u0000"+
		"\u0000\u00f7\u00f8\n\r\u0000\u0000\u00f8\u00f9\u0007\u0002\u0000\u0000"+
		"\u00f9\u00fa\u0003\n\u0005\u000e\u00fa\u00fb\u0006\u0005\uffff\uffff\u0000"+
		"\u00fb\u00fc\u0006\u0005\uffff\uffff\u0000\u00fc\u0162\u0001\u0000\u0000"+
		"\u0000\u00fd\u00fe\n\f\u0000\u0000\u00fe\u00ff\u0007\u0003\u0000\u0000"+
		"\u00ff\u0100\u0003\n\u0005\r\u0100\u0101\u0006\u0005\uffff\uffff\u0000"+
		"\u0101\u0102\u0006\u0005\uffff\uffff\u0000\u0102\u0162\u0001\u0000\u0000"+
		"\u0000\u0103\u0104\n\u000b\u0000\u0000\u0104\u0105\u0007\u0004\u0000\u0000"+
		"\u0105\u0106\u0003\n\u0005\f\u0106\u0107\u0006\u0005\uffff\uffff\u0000"+
		"\u0107\u0108\u0006\u0005\uffff\uffff\u0000\u0108\u0162\u0001\u0000\u0000"+
		"\u0000\u0109\u010a\n\n\u0000\u0000\u010a\u010b\u0007\u0005\u0000\u0000"+
		"\u010b\u010c\u0003\n\u0005\u000b\u010c\u010d\u0006\u0005\uffff\uffff\u0000"+
		"\u010d\u010e\u0006\u0005\uffff\uffff\u0000\u010e\u0162\u0001\u0000\u0000"+
		"\u0000\u010f\u0110\n\t\u0000\u0000\u0110\u0111\u0007\u0006\u0000\u0000"+
		"\u0111\u0112\u0003\n\u0005\n\u0112\u0113\u0006\u0005\uffff\uffff\u0000"+
		"\u0113\u0114\u0006\u0005\uffff\uffff\u0000\u0114\u0162\u0001\u0000\u0000"+
		"\u0000\u0115\u0116\n\b\u0000\u0000\u0116\u0117\u0005,\u0000\u0000\u0117"+
		"\u0118\u0003\n\u0005\t\u0118\u0119\u0006\u0005\uffff\uffff\u0000\u0119"+
		"\u011a\u0006\u0005\uffff\uffff\u0000\u011a\u0162\u0001\u0000\u0000\u0000"+
		"\u011b\u011c\n\u0007\u0000\u0000\u011c\u011d\u00050\u0000\u0000\u011d"+
		"\u011e\u0003\n\u0005\b\u011e\u011f\u0006\u0005\uffff\uffff\u0000\u011f"+
		"\u0120\u0006\u0005\uffff\uffff\u0000\u0120\u0162\u0001\u0000\u0000\u0000"+
		"\u0121\u0122\n\u0006\u0000\u0000\u0122\u0123\u0005-\u0000\u0000\u0123"+
		"\u0124\u0003\n\u0005\u0007\u0124\u0125\u0006\u0005\uffff\uffff\u0000\u0125"+
		"\u0126\u0006\u0005\uffff\uffff\u0000\u0126\u0162\u0001\u0000\u0000\u0000"+
		"\u0127\u0128\n\u0005\u0000\u0000\u0128\u0129\u0005.\u0000\u0000\u0129"+
		"\u012a\u0003\n\u0005\u0006\u012a\u012b\u0006\u0005\uffff\uffff\u0000\u012b"+
		"\u012c\u0006\u0005\uffff\uffff\u0000\u012c\u0162\u0001\u0000\u0000\u0000"+
		"\u012d\u012e\n\u0004\u0000\u0000\u012e\u012f\u0005/\u0000\u0000\u012f"+
		"\u0130\u0003\n\u0005\u0005\u0130\u0131\u0006\u0005\uffff\uffff\u0000\u0131"+
		"\u0132\u0006\u0005\uffff\uffff\u0000\u0132\u0162\u0001\u0000\u0000\u0000"+
		"\u0133\u0134\n\u0003\u0000\u0000\u0134\u0135\u00053\u0000\u0000\u0135"+
		"\u0136\u0003\n\u0005\u0000\u0136\u0137\u00054\u0000\u0000\u0137\u0138"+
		"\u0003\n\u0005\u0004\u0138\u0139\u0006\u0005\uffff\uffff\u0000\u0139\u013a"+
		"\u0006\u0005\uffff\uffff\u0000\u013a\u0162\u0001\u0000\u0000\u0000\u013b"+
		"\u013c\n\u0002\u0000\u0000\u013c\u013d\u0003\u0012\t\u0000\u013d\u013e"+
		"\u0003\n\u0005\u0003\u013e\u013f\u0006\u0005\uffff\uffff\u0000\u013f\u0140"+
		"\u0006\u0005\uffff\uffff\u0000\u0140\u0162\u0001\u0000\u0000\u0000\u0141"+
		"\u0142\n\u0014\u0000\u0000\u0142\u0143\u0005\u001b\u0000\u0000\u0143\u0144"+
		"\u0003\n\u0005\u0000\u0144\u0145\u0005\u001c\u0000\u0000\u0145\u0146\u0006"+
		"\u0005\uffff\uffff\u0000\u0146\u0162\u0001\u0000\u0000\u0000\u0147\u0148"+
		"\n\u0013\u0000\u0000\u0148\u0149\u0005\u0019\u0000\u0000\u0149\u014a\u0003"+
		"\f\u0006\u0000\u014a\u014b\u0005\u001a\u0000\u0000\u014b\u014c\u0006\u0005"+
		"\uffff\uffff\u0000\u014c\u0162\u0001\u0000\u0000\u0000\u014d\u014e\n\u0012"+
		"\u0000\u0000\u014e\u014f\u0005\u0019\u0000\u0000\u014f\u0150\u0005\u001a"+
		"\u0000\u0000\u0150\u0162\u0006\u0005\uffff\uffff\u0000\u0151\u0152\n\u0011"+
		"\u0000\u0000\u0152\u0153\u0005&\u0000\u0000\u0153\u0162\u0006\u0005\uffff"+
		"\uffff\u0000\u0154\u0155\n\u0010\u0000\u0000\u0155\u0156\u0005(\u0000"+
		"\u0000\u0156\u0162\u0006\u0005\uffff\uffff\u0000\u0157\u0158\n\u0001\u0000"+
		"\u0000\u0158\u015d\u0006\u0005\uffff\uffff\u0000\u0159\u015a\u00056\u0000"+
		"\u0000\u015a\u015b\u0003\n\u0005\u0000\u015b\u015c\u0006\u0005\uffff\uffff"+
		"\u0000\u015c\u015e\u0001\u0000\u0000\u0000\u015d\u0159\u0001\u0000\u0000"+
		"\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f\u015d\u0001\u0000\u0000"+
		"\u0000\u015f\u0160\u0001\u0000\u0000\u0000\u0160\u0162\u0001\u0000\u0000"+
		"\u0000\u0161\u00f7\u0001\u0000\u0000\u0000\u0161\u00fd\u0001\u0000\u0000"+
		"\u0000\u0161\u0103\u0001\u0000\u0000\u0000\u0161\u0109\u0001\u0000\u0000"+
		"\u0000\u0161\u010f\u0001\u0000\u0000\u0000\u0161\u0115\u0001\u0000\u0000"+
		"\u0000\u0161\u011b\u0001\u0000\u0000\u0000\u0161\u0121\u0001\u0000\u0000"+
		"\u0000\u0161\u0127\u0001\u0000\u0000\u0000\u0161\u012d\u0001\u0000\u0000"+
		"\u0000\u0161\u0133\u0001\u0000\u0000\u0000\u0161\u013b\u0001\u0000\u0000"+
		"\u0000\u0161\u0141\u0001\u0000\u0000\u0000\u0161\u0147\u0001\u0000\u0000"+
		"\u0000\u0161\u014d\u0001\u0000\u0000\u0000\u0161\u0151\u0001\u0000\u0000"+
		"\u0000\u0161\u0154\u0001\u0000\u0000\u0000\u0161\u0157\u0001\u0000\u0000"+
		"\u0000\u0162\u0165\u0001\u0000\u0000\u0000\u0163\u0161\u0001\u0000\u0000"+
		"\u0000\u0163\u0164\u0001\u0000\u0000\u0000\u0164\u000b\u0001\u0000\u0000"+
		"\u0000\u0165\u0163\u0001\u0000\u0000\u0000\u0166\u0167\u0003\n\u0005\u0000"+
		"\u0167\u016e\u0006\u0006\uffff\uffff\u0000\u0168\u0169\u00056\u0000\u0000"+
		"\u0169\u016a\u0003\n\u0005\u0000\u016a\u016b\u0006\u0006\uffff\uffff\u0000"+
		"\u016b\u016d\u0001\u0000\u0000\u0000\u016c\u0168\u0001\u0000\u0000\u0000"+
		"\u016d\u0170\u0001\u0000\u0000\u0000\u016e\u016c\u0001\u0000\u0000\u0000"+
		"\u016e\u016f\u0001\u0000\u0000\u0000\u016f\r\u0001\u0000\u0000\u0000\u0170"+
		"\u016e\u0001\u0000\u0000\u0000\u0171\u0172\u0005,\u0000\u0000\u0172\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u0173\u0174\u0005)\u0000\u0000\u0174\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u0175\u0176\u0005%\u0000\u0000\u0176\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u0177\u0178\u0005\'\u0000\u0000\u0178\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u0179\u017a\u00052\u0000\u0000\u017a\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u017b\u017c\u00051\u0000\u0000\u017c\u017e"+
		"\u0006\u0007\uffff\uffff\u0000\u017d\u0171\u0001\u0000\u0000\u0000\u017d"+
		"\u0173\u0001\u0000\u0000\u0000\u017d\u0175\u0001\u0000\u0000\u0000\u017d"+
		"\u0177\u0001\u0000\u0000\u0000\u017d\u0179\u0001\u0000\u0000\u0000\u017d"+
		"\u017b\u0001\u0000\u0000\u0000\u017e\u000f\u0001\u0000\u0000\u0000\u017f"+
		"\u0180\u0006\b\uffff\uffff\u0000\u0180\u0181\u0005\u0019\u0000\u0000\u0181"+
		"\u0182\u0003.\u0017\u0000\u0182\u0183\u0006\b\uffff\uffff\u0000\u0183"+
		"\u0184\u0005\u001a\u0000\u0000\u0184\u0185\u0003\u0010\b\u0000\u0185\u0186"+
		"\u0006\b\uffff\uffff\u0000\u0186\u018f\u0001\u0000\u0000\u0000\u0187\u0188"+
		"\u0006\b\uffff\uffff\u0000\u0188\u0189\u0003\n\u0005\u0000\u0189\u018a"+
		"\u0006\b\uffff\uffff\u0000\u018a\u018f\u0001\u0000\u0000\u0000\u018b\u018c"+
		"\u0006\b\uffff\uffff\u0000\u018c\u018d\u0005I\u0000\u0000\u018d\u018f"+
		"\u0006\b\uffff\uffff\u0000\u018e\u017f\u0001\u0000\u0000\u0000\u018e\u0187"+
		"\u0001\u0000\u0000\u0000\u018e\u018b\u0001\u0000\u0000\u0000\u018f\u0011"+
		"\u0001\u0000\u0000\u0000\u0190\u0191\u00057\u0000\u0000\u0191\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u0192\u0193\u00058\u0000\u0000\u0193\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u0194\u0195\u00059\u0000\u0000\u0195\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u0196\u0197\u0005:\u0000\u0000\u0197\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u0198\u0199\u0005;\u0000\u0000\u0199\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u019a\u019b\u0005<\u0000\u0000\u019b\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u019c\u019d\u0005=\u0000\u0000\u019d\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u019e\u019f\u0005>\u0000\u0000\u019f\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u01a0\u01a1\u0005?\u0000\u0000\u01a1\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u01a2\u01a3\u0005@\u0000\u0000\u01a3\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u01a4\u01a5\u0005A\u0000\u0000\u01a5\u01a7\u0006"+
		"\t\uffff\uffff\u0000\u01a6\u0190\u0001\u0000\u0000\u0000\u01a6\u0192\u0001"+
		"\u0000\u0000\u0000\u01a6\u0194\u0001\u0000\u0000\u0000\u01a6\u0196\u0001"+
		"\u0000\u0000\u0000\u01a6\u0198\u0001\u0000\u0000\u0000\u01a6\u019a\u0001"+
		"\u0000\u0000\u0000\u01a6\u019c\u0001\u0000\u0000\u0000\u01a6\u019e\u0001"+
		"\u0000\u0000\u0000\u01a6\u01a0\u0001\u0000\u0000\u0000\u01a6\u01a2\u0001"+
		"\u0000\u0000\u0000\u01a6\u01a4\u0001\u0000\u0000\u0000\u01a7\u0013\u0001"+
		"\u0000\u0000\u0000\u01a8\u01aa\u0007\u0001\u0000\u0000\u01a9\u01a8\u0001"+
		"\u0000\u0000\u0000\u01aa\u01ad\u0001\u0000\u0000\u0000\u01ab\u01a9\u0001"+
		"\u0000\u0000\u0000\u01ab\u01ac\u0001\u0000\u0000\u0000\u01ac\u01ae\u0001"+
		"\u0000\u0000\u0000\u01ad\u01ab\u0001\u0000\u0000\u0000\u01ae\u01af\u0003"+
		"\u0016\u000b\u0000\u01af\u01b3\u0006\n\uffff\uffff\u0000\u01b0\u01b1\u0003"+
		"\u001a\r\u0000\u01b1\u01b2\u0006\n\uffff\uffff\u0000\u01b2\u01b4\u0001"+
		"\u0000\u0000\u0000\u01b3\u01b0\u0001\u0000\u0000\u0000\u01b3\u01b4\u0001"+
		"\u0000\u0000\u0000\u01b4\u01b5\u0001\u0000\u0000\u0000\u01b5\u01b6\u0005"+
		"N\u0000\u0000\u01b6\u0015\u0001\u0000\u0000\u0000\u01b7\u01b8\u0006\u000b"+
		"\uffff\uffff\u0000\u01b8\u01b9\u0003\u0018\f\u0000\u01b9\u01bf\u0006\u000b"+
		"\uffff\uffff\u0000\u01ba\u01bb\u0003\u0018\f\u0000\u01bb\u01bc\u0006\u000b"+
		"\uffff\uffff\u0000\u01bc\u01be\u0001\u0000\u0000\u0000\u01bd\u01ba\u0001"+
		"\u0000\u0000\u0000\u01be\u01c1\u0001\u0000\u0000\u0000\u01bf\u01bd\u0001"+
		"\u0000\u0000\u0000\u01bf\u01c0\u0001\u0000\u0000\u0000\u01c0\u0017\u0001"+
		"\u0000\u0000\u0000\u01c1\u01bf\u0001\u0000\u0000\u0000\u01c2\u01c3\u0005"+
		"\u0014\u0000\u0000\u01c3\u01c4\u0003\u001e\u000f\u0000\u01c4\u01c5\u0005"+
		"F\u0000\u0000\u01c5\u01c6\u0006\f\uffff\uffff\u0000\u01c6\u01cd\u0001"+
		"\u0000\u0000\u0000\u01c7\u01c8\u0003\u001e\u000f\u0000\u01c8\u01c9\u0006"+
		"\f\uffff\uffff\u0000\u01c9\u01cd\u0001\u0000\u0000\u0000\u01ca\u01cb\u0005"+
		"\u0004\u0000\u0000\u01cb\u01cd\u0006\f\uffff\uffff\u0000\u01cc\u01c2\u0001"+
		"\u0000\u0000\u0000\u01cc\u01c7\u0001\u0000\u0000\u0000\u01cc\u01ca\u0001"+
		"\u0000\u0000\u0000\u01cd\u0019\u0001\u0000\u0000\u0000\u01ce\u01cf\u0003"+
		"\u001c\u000e\u0000\u01cf\u01d6\u0006\r\uffff\uffff\u0000\u01d0\u01d1\u0005"+
		"6\u0000\u0000\u01d1\u01d2\u0003\u001c\u000e\u0000\u01d2\u01d3\u0006\r"+
		"\uffff\uffff\u0000\u01d3\u01d5\u0001\u0000\u0000\u0000\u01d4\u01d0\u0001"+
		"\u0000\u0000\u0000\u01d5\u01d8\u0001\u0000\u0000\u0000\u01d6\u01d4\u0001"+
		"\u0000\u0000\u0000\u01d6\u01d7\u0001\u0000\u0000\u0000\u01d7\u001b\u0001"+
		"\u0000\u0000\u0000\u01d8\u01d6\u0001\u0000\u0000\u0000\u01d9\u01da\u0003"+
		"\"\u0011\u0000\u01da\u01df\u0006\u000e\uffff\uffff\u0000\u01db\u01dc\u0005"+
		"7\u0000\u0000\u01dc\u01dd\u00034\u001a\u0000\u01dd\u01de\u0006\u000e\uffff"+
		"\uffff\u0000\u01de\u01e0\u0001\u0000\u0000\u0000\u01df\u01db\u0001\u0000"+
		"\u0000\u0000\u01df\u01e0\u0001\u0000\u0000\u0000\u01e0\u001d\u0001\u0000"+
		"\u0000\u0000\u01e1\u01e2\u0005\u0016\u0000\u0000\u01e2\u01f8\u0006\u000f"+
		"\uffff\uffff\u0000\u01e3\u01e4\u0005\u0003\u0000\u0000\u01e4\u01f8\u0006"+
		"\u000f\uffff\uffff\u0000\u01e5\u01e6\u0005\u0010\u0000\u0000\u01e6\u01f8"+
		"\u0006\u000f\uffff\uffff\u0000\u01e7\u01e8\u0005\r\u0000\u0000\u01e8\u01f8"+
		"\u0006\u000f\uffff\uffff\u0000\u01e9\u01ea\u0005\u000e\u0000\u0000\u01ea"+
		"\u01f8\u0006\u000f\uffff\uffff\u0000\u01eb\u01ec\u0005\n\u0000\u0000\u01ec"+
		"\u01f8\u0006\u000f\uffff\uffff\u0000\u01ed\u01ee\u0005\b\u0000\u0000\u01ee"+
		"\u01f8\u0006\u000f\uffff\uffff\u0000\u01ef\u01f0\u0005\u0011\u0000\u0000"+
		"\u01f0\u01f8\u0006\u000f\uffff\uffff\u0000\u01f1\u01f2\u0005\u0015\u0000"+
		"\u0000\u01f2\u01f8\u0006\u000f\uffff\uffff\u0000\u01f3\u01f4\u0005\u0018"+
		"\u0000\u0000\u01f4\u01f8\u0006\u000f\uffff\uffff\u0000\u01f5\u01f6\u0005"+
		"F\u0000\u0000\u01f6\u01f8\u0006\u000f\uffff\uffff\u0000\u01f7\u01e1\u0001"+
		"\u0000\u0000\u0000\u01f7\u01e3\u0001\u0000\u0000\u0000\u01f7\u01e5\u0001"+
		"\u0000\u0000\u0000\u01f7\u01e7\u0001\u0000\u0000\u0000\u01f7\u01e9\u0001"+
		"\u0000\u0000\u0000\u01f7\u01eb\u0001\u0000\u0000\u0000\u01f7\u01ed\u0001"+
		"\u0000\u0000\u0000\u01f7\u01ef\u0001\u0000\u0000\u0000\u01f7\u01f1\u0001"+
		"\u0000\u0000\u0000\u01f7\u01f3\u0001\u0000\u0000\u0000\u01f7\u01f5\u0001"+
		"\u0000\u0000\u0000\u01f8\u001f\u0001\u0000\u0000\u0000\u01f9\u01fa\u0003"+
		"\u001e\u000f\u0000\u01fa\u01ff\u0006\u0010\uffff\uffff\u0000\u01fb\u01fc"+
		"\u0005\u0004\u0000\u0000\u01fc\u01fe\u0006\u0010\uffff\uffff\u0000\u01fd"+
		"\u01fb\u0001\u0000\u0000\u0000\u01fe\u0201\u0001\u0000\u0000\u0000\u01ff"+
		"\u01fd\u0001\u0000\u0000\u0000\u01ff\u0200\u0001\u0000\u0000\u0000\u0200"+
		"\u0205\u0001\u0000\u0000\u0000\u0201\u01ff\u0001\u0000\u0000\u0000\u0202"+
		"\u0203\u0003 \u0010\u0000\u0203\u0204\u0006\u0010\uffff\uffff\u0000\u0204"+
		"\u0206\u0001\u0000\u0000\u0000\u0205\u0202\u0001\u0000\u0000\u0000\u0205"+
		"\u0206\u0001\u0000\u0000\u0000\u0206!\u0001\u0000\u0000\u0000\u0207\u020b"+
		"\u0006\u0011\uffff\uffff\u0000\u0208\u0209\u0003&\u0013\u0000\u0209\u020a"+
		"\u0006\u0011\uffff\uffff\u0000\u020a\u020c\u0001\u0000\u0000\u0000\u020b"+
		"\u0208\u0001\u0000\u0000\u0000\u020b\u020c\u0001\u0000\u0000\u0000\u020c"+
		"\u020d\u0001\u0000\u0000\u0000\u020d\u020e\u0003$\u0012\u0000\u020e\u020f"+
		"\u0006\u0011\uffff\uffff\u0000\u020f#\u0001\u0000\u0000\u0000\u0210\u0211"+
		"\u0006\u0012\uffff\uffff\u0000\u0211\u0212\u0005F\u0000\u0000\u0212\u0219"+
		"\u0006\u0012\uffff\uffff\u0000\u0213\u0214\u0005\u0019\u0000\u0000\u0214"+
		"\u0215\u0003\"\u0011\u0000\u0215\u0216\u0005\u001a\u0000\u0000\u0216\u0217"+
		"\u0006\u0012\uffff\uffff\u0000\u0217\u0219\u0001\u0000\u0000\u0000\u0218"+
		"\u0210\u0001\u0000\u0000\u0000\u0218\u0213\u0001\u0000\u0000\u0000\u0219"+
		"\u0231\u0001\u0000\u0000\u0000\u021a\u021b\n\u0002\u0000\u0000\u021b\u021c"+
		"\u0005\u001b\u0000\u0000\u021c\u0220\u0006\u0012\uffff\uffff\u0000\u021d"+
		"\u021e\u0003\n\u0005\u0000\u021e\u021f\u0006\u0012\uffff\uffff\u0000\u021f"+
		"\u0221\u0001\u0000\u0000\u0000\u0220\u021d\u0001\u0000\u0000\u0000\u0220"+
		"\u0221\u0001\u0000\u0000\u0000\u0221\u0222\u0001\u0000\u0000\u0000\u0222"+
		"\u0230\u0005\u001c\u0000\u0000\u0223\u0224\n\u0001\u0000\u0000\u0224\u0225"+
		"\u0005\u0019\u0000\u0000\u0225\u022c\u0006\u0012\uffff\uffff\u0000\u0226"+
		"\u0227\u0003(\u0014\u0000\u0227\u0228\u0006\u0012\uffff\uffff\u0000\u0228"+
		"\u022d\u0001\u0000\u0000\u0000\u0229\u022a\u0003,\u0016\u0000\u022a\u022b"+
		"\u0006\u0012\uffff\uffff\u0000\u022b\u022d\u0001\u0000\u0000\u0000\u022c"+
		"\u0226\u0001\u0000\u0000\u0000\u022c\u0229\u0001\u0000\u0000\u0000\u022c"+
		"\u022d\u0001\u0000\u0000\u0000\u022d\u022e\u0001\u0000\u0000\u0000\u022e"+
		"\u0230\u0005\u001a\u0000\u0000\u022f\u021a\u0001\u0000\u0000\u0000\u022f"+
		"\u0223\u0001\u0000\u0000\u0000\u0230\u0233\u0001\u0000\u0000\u0000\u0231"+
		"\u022f\u0001\u0000\u0000\u0000\u0231\u0232\u0001\u0000\u0000\u0000\u0232"+
		"%\u0001\u0000\u0000\u0000\u0233\u0231\u0001\u0000\u0000\u0000\u0234\u023d"+
		"\u0006\u0013\uffff\uffff\u0000\u0235\u023b\u0005)\u0000\u0000\u0236\u0238"+
		"\u0005\u0004\u0000\u0000\u0237\u0236\u0001\u0000\u0000\u0000\u0238\u0239"+
		"\u0001\u0000\u0000\u0000\u0239\u0237\u0001\u0000\u0000\u0000\u0239\u023a"+
		"\u0001\u0000\u0000\u0000\u023a\u023c\u0001\u0000\u0000\u0000\u023b\u0237"+
		"\u0001\u0000\u0000\u0000\u023b\u023c\u0001\u0000\u0000\u0000\u023c\u023e"+
		"\u0001\u0000\u0000\u0000\u023d\u0235\u0001\u0000\u0000\u0000\u023e\u023f"+
		"\u0001\u0000\u0000\u0000\u023f\u023d\u0001\u0000\u0000\u0000\u023f\u0240"+
		"\u0001\u0000\u0000\u0000\u0240\'\u0001\u0000\u0000\u0000\u0241\u0242\u0003"+
		"*\u0015\u0000\u0242\u0249\u0006\u0014\uffff\uffff\u0000\u0243\u0244\u0005"+
		"6\u0000\u0000\u0244\u0245\u0003*\u0015\u0000\u0245\u0246\u0006\u0014\uffff"+
		"\uffff\u0000\u0246\u0248\u0001\u0000\u0000\u0000\u0247\u0243\u0001\u0000"+
		"\u0000\u0000\u0248\u024b\u0001\u0000\u0000\u0000\u0249\u0247\u0001\u0000"+
		"\u0000\u0000\u0249\u024a\u0001\u0000\u0000\u0000\u024a)\u0001\u0000\u0000"+
		"\u0000\u024b\u0249\u0001\u0000\u0000\u0000\u024c\u024d\u0003\u0016\u000b"+
		"\u0000\u024d\u0256\u0006\u0015\uffff\uffff\u0000\u024e\u024f\u0003\"\u0011"+
		"\u0000\u024f\u0250\u0006\u0015\uffff\uffff\u0000\u0250\u0257\u0001\u0000"+
		"\u0000\u0000\u0251\u0252\u00030\u0018\u0000\u0252\u0253\u0006\u0015\uffff"+
		"\uffff\u0000\u0253\u0255\u0001\u0000\u0000\u0000\u0254\u0251\u0001\u0000"+
		"\u0000\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u0257\u0001\u0000"+
		"\u0000\u0000\u0256\u024e\u0001\u0000\u0000\u0000\u0256\u0254\u0001\u0000"+
		"\u0000\u0000\u0257+\u0001\u0000\u0000\u0000\u0258\u0259\u0005F\u0000\u0000"+
		"\u0259\u025f\u0006\u0016\uffff\uffff\u0000\u025a\u025b\u00056\u0000\u0000"+
		"\u025b\u025c\u0005F\u0000\u0000\u025c\u025e\u0006\u0016\uffff\uffff\u0000"+
		"\u025d\u025a\u0001\u0000\u0000\u0000\u025e\u0261\u0001\u0000\u0000\u0000"+
		"\u025f\u025d\u0001\u0000\u0000\u0000\u025f\u0260\u0001\u0000\u0000\u0000"+
		"\u0260-\u0001\u0000\u0000\u0000\u0261\u025f\u0001\u0000\u0000\u0000\u0262"+
		"\u0263\u0003 \u0010\u0000\u0263\u0267\u0006\u0017\uffff\uffff\u0000\u0264"+
		"\u0265\u00030\u0018\u0000\u0265\u0266\u0006\u0017\uffff\uffff\u0000\u0266"+
		"\u0268\u0001\u0000\u0000\u0000\u0267\u0264\u0001\u0000\u0000\u0000\u0267"+
		"\u0268\u0001\u0000\u0000\u0000\u0268/\u0001\u0000\u0000\u0000\u0269\u026a"+
		"\u0006\u0018\uffff\uffff\u0000\u026a\u026b\u0003&\u0013\u0000\u026b\u026c"+
		"\u0006\u0018\uffff\uffff\u0000\u026c\u0277\u0001\u0000\u0000\u0000\u026d"+
		"\u0271\u0006\u0018\uffff\uffff\u0000\u026e\u026f\u0003&\u0013\u0000\u026f"+
		"\u0270\u0006\u0018\uffff\uffff\u0000\u0270\u0272\u0001\u0000\u0000\u0000"+
		"\u0271\u026e\u0001\u0000\u0000\u0000\u0271\u0272\u0001\u0000\u0000\u0000"+
		"\u0272\u0273\u0001\u0000\u0000\u0000\u0273\u0274\u00032\u0019\u0000\u0274"+
		"\u0275\u0006\u0018\uffff\uffff\u0000\u0275\u0277\u0001\u0000\u0000\u0000"+
		"\u0276\u0269\u0001\u0000\u0000\u0000\u0276\u026d\u0001\u0000\u0000\u0000"+
		"\u02771\u0001\u0000\u0000\u0000\u0278\u0279\u0006\u0019\uffff\uffff\u0000"+
		"\u0279\u027a\u0006\u0019\uffff\uffff\u0000\u027a\u027e\u0005\u001b\u0000"+
		"\u0000\u027b\u027c\u0003\n\u0005\u0000\u027c\u027d\u0006\u0019\uffff\uffff"+
		"\u0000\u027d\u027f\u0001\u0000\u0000\u0000\u027e\u027b\u0001\u0000\u0000"+
		"\u0000\u027e\u027f\u0001\u0000\u0000\u0000\u027f\u0280\u0001\u0000\u0000"+
		"\u0000\u0280\u028f\u0005\u001c\u0000\u0000\u0281\u0282\u0006\u0019\uffff"+
		"\uffff\u0000\u0282\u028b\u0005\u0019\u0000\u0000\u0283\u0284\u00030\u0018"+
		"\u0000\u0284\u0285\u0006\u0019\uffff\uffff\u0000\u0285\u028c\u0001\u0000"+
		"\u0000\u0000\u0286\u0287\u0003(\u0014\u0000\u0287\u0288\u0006\u0019\uffff"+
		"\uffff\u0000\u0288\u028a\u0001\u0000\u0000\u0000\u0289\u0286\u0001\u0000"+
		"\u0000\u0000\u0289\u028a\u0001\u0000\u0000\u0000\u028a\u028c\u0001\u0000"+
		"\u0000\u0000\u028b\u0283\u0001\u0000\u0000\u0000\u028b\u0289\u0001\u0000"+
		"\u0000\u0000\u028c\u028d\u0001\u0000\u0000\u0000\u028d\u028f\u0005\u001a"+
		"\u0000\u0000\u028e\u0278\u0001\u0000\u0000\u0000\u028e\u0281\u0001\u0000"+
		"\u0000\u0000\u028f\u02a6\u0001\u0000\u0000\u0000\u0290\u0291\n\u0002\u0000"+
		"\u0000\u0291\u0292\u0006\u0019\uffff\uffff\u0000\u0292\u0293\u0006\u0019"+
		"\uffff\uffff\u0000\u0293\u0297\u0005\u001b\u0000\u0000\u0294\u0295\u0003"+
		"\n\u0005\u0000\u0295\u0296\u0006\u0019\uffff\uffff\u0000\u0296\u0298\u0001"+
		"\u0000\u0000\u0000\u0297\u0294\u0001\u0000\u0000\u0000\u0297\u0298\u0001"+
		"\u0000\u0000\u0000\u0298\u0299\u0001\u0000\u0000\u0000\u0299\u02a5\u0005"+
		"\u001c\u0000\u0000\u029a\u029b\n\u0001\u0000\u0000\u029b\u029c\u0006\u0019"+
		"\uffff\uffff\u0000\u029c\u029d\u0006\u0019\uffff\uffff\u0000\u029d\u02a1"+
		"\u0005\u0019\u0000\u0000\u029e\u029f\u0003(\u0014\u0000\u029f\u02a0\u0006"+
		"\u0019\uffff\uffff\u0000\u02a0\u02a2\u0001\u0000\u0000\u0000\u02a1\u029e"+
		"\u0001\u0000\u0000\u0000\u02a1\u02a2\u0001\u0000\u0000\u0000\u02a2\u02a3"+
		"\u0001\u0000\u0000\u0000\u02a3\u02a5\u0005\u001a\u0000\u0000\u02a4\u0290"+
		"\u0001\u0000\u0000\u0000\u02a4\u029a\u0001\u0000\u0000\u0000\u02a5\u02a8"+
		"\u0001\u0000\u0000\u0000\u02a6\u02a4\u0001\u0000\u0000\u0000\u02a6\u02a7"+
		"\u0001\u0000\u0000\u0000\u02a73\u0001\u0000\u0000\u0000\u02a8\u02a6\u0001"+
		"\u0000\u0000\u0000\u02a9\u02aa\u0006\u001a\uffff\uffff\u0000\u02aa\u02ab"+
		"\u0003\n\u0005\u0000\u02ab\u02ac\u0006\u001a\uffff\uffff\u0000\u02ac\u02b7"+
		"\u0001\u0000\u0000\u0000\u02ad\u02ae\u0006\u001a\uffff\uffff\u0000\u02ae"+
		"\u02af\u0005\u001d\u0000\u0000\u02af\u02b0\u00036\u001b\u0000\u02b0\u02b2"+
		"\u0006\u001a\uffff\uffff\u0000\u02b1\u02b3\u00056\u0000\u0000\u02b2\u02b1"+
		"\u0001\u0000\u0000\u0000\u02b2\u02b3\u0001\u0000\u0000\u0000\u02b3\u02b4"+
		"\u0001\u0000\u0000\u0000\u02b4\u02b5\u0005\u001e\u0000\u0000\u02b5\u02b7"+
		"\u0001\u0000\u0000\u0000\u02b6\u02a9\u0001\u0000\u0000\u0000\u02b6\u02ad"+
		"\u0001\u0000\u0000\u0000\u02b75\u0001\u0000\u0000\u0000\u02b8\u02bc\u0006"+
		"\u001b\uffff\uffff\u0000\u02b9\u02ba\u00038\u001c\u0000\u02ba\u02bb\u0006"+
		"\u001b\uffff\uffff\u0000\u02bb\u02bd\u0001\u0000\u0000\u0000\u02bc\u02b9"+
		"\u0001\u0000\u0000\u0000\u02bc\u02bd\u0001\u0000\u0000\u0000\u02bd\u02be"+
		"\u0001\u0000\u0000\u0000\u02be\u02bf\u00034\u001a\u0000\u02bf\u02cb\u0006"+
		"\u001b\uffff\uffff\u0000\u02c0\u02c4\u00056\u0000\u0000\u02c1\u02c2\u0003"+
		"8\u001c\u0000\u02c2\u02c3\u0006\u001b\uffff\uffff\u0000\u02c3\u02c5\u0001"+
		"\u0000\u0000\u0000\u02c4\u02c1\u0001\u0000\u0000\u0000\u02c4\u02c5\u0001"+
		"\u0000\u0000\u0000\u02c5\u02c6\u0001\u0000\u0000\u0000\u02c6\u02c7\u0003"+
		"4\u001a\u0000\u02c7\u02c8\u0006\u001b\uffff\uffff\u0000\u02c8\u02ca\u0001"+
		"\u0000\u0000\u0000\u02c9\u02c0\u0001\u0000\u0000\u0000\u02ca\u02cd\u0001"+
		"\u0000\u0000\u0000\u02cb\u02c9\u0001\u0000\u0000\u0000\u02cb\u02cc\u0001"+
		"\u0000\u0000\u0000\u02cc7\u0001\u0000\u0000\u0000\u02cd\u02cb\u0001\u0000"+
		"\u0000\u0000\u02ce\u02d2\u0006\u001c\uffff\uffff\u0000\u02cf\u02d0\u0003"+
		":\u001d\u0000\u02d0\u02d1\u0006\u001c\uffff\uffff\u0000\u02d1\u02d3\u0001"+
		"\u0000\u0000\u0000\u02d2\u02cf\u0001\u0000\u0000\u0000\u02d3\u02d4\u0001"+
		"\u0000\u0000\u0000\u02d4\u02d2\u0001\u0000\u0000\u0000\u02d4\u02d5\u0001"+
		"\u0000\u0000\u0000\u02d5\u02d6\u0001\u0000\u0000\u0000\u02d6\u02d7\u0005"+
		"7\u0000\u0000\u02d79\u0001\u0000\u0000\u0000\u02d8\u02d9\u0006\u001d\uffff"+
		"\uffff\u0000\u02d9\u02da\u0005\u001b\u0000\u0000\u02da\u02db\u0003\n\u0005"+
		"\u0000\u02db\u02dc\u0006\u001d\uffff\uffff\u0000\u02dc\u02dd\u0005\u001c"+
		"\u0000\u0000\u02dd\u02e2\u0001\u0000\u0000\u0000\u02de\u02df\u0005E\u0000"+
		"\u0000\u02df\u02e0\u0005F\u0000\u0000\u02e0\u02e2\u0006\u001d\uffff\uffff"+
		"\u0000\u02e1\u02d8\u0001\u0000\u0000\u0000\u02e1\u02de\u0001\u0000\u0000"+
		"\u0000\u02e2;\u0001\u0000\u0000\u0000\u02e3\u02e4\u0003>\u001f\u0000\u02e4"+
		"\u02e5\u0006\u001e\uffff\uffff\u0000\u02e5\u02f3\u0001\u0000\u0000\u0000"+
		"\u02e6\u02e7\u0003B!\u0000\u02e7\u02e8\u0006\u001e\uffff\uffff\u0000\u02e8"+
		"\u02f3\u0001\u0000\u0000\u0000\u02e9\u02ea\u0003D\"\u0000\u02ea\u02eb"+
		"\u0006\u001e\uffff\uffff\u0000\u02eb\u02f3\u0001\u0000\u0000\u0000\u02ec"+
		"\u02ed\u0003F#\u0000\u02ed\u02ee\u0006\u001e\uffff\uffff\u0000\u02ee\u02f3"+
		"\u0001\u0000\u0000\u0000\u02ef\u02f0\u0003N\'\u0000\u02f0\u02f1\u0006"+
		"\u001e\uffff\uffff\u0000\u02f1\u02f3\u0001\u0000\u0000\u0000\u02f2\u02e3"+
		"\u0001\u0000\u0000\u0000\u02f2\u02e6\u0001\u0000\u0000\u0000\u02f2\u02e9"+
		"\u0001\u0000\u0000\u0000\u02f2\u02ec\u0001\u0000\u0000\u0000\u02f2\u02ef"+
		"\u0001\u0000\u0000\u0000\u02f3=\u0001\u0000\u0000\u0000\u02f4\u02f5\u0006"+
		"\u001f\uffff\uffff\u0000\u02f5\u02f9\u00054\u0000\u0000\u02f6\u02f8\u0005"+
		"N\u0000\u0000\u02f7\u02f6\u0001\u0000\u0000\u0000\u02f8\u02fb\u0001\u0000"+
		"\u0000\u0000\u02f9\u02f7\u0001\u0000\u0000\u0000\u02f9\u02fa\u0001\u0000"+
		"\u0000\u0000\u02fa\u0315\u0001\u0000\u0000\u0000\u02fb\u02f9\u0001\u0000"+
		"\u0000\u0000\u02fc\u02fd\u0003@ \u0000\u02fd\u0306\u0006\u001f\uffff\uffff"+
		"\u0000\u02fe\u0300\u0005Q\u0000\u0000\u02ff\u02fe\u0001\u0000\u0000\u0000"+
		"\u0300\u0301\u0001\u0000\u0000\u0000\u0301\u02ff\u0001\u0000\u0000\u0000"+
		"\u0301\u0302\u0001\u0000\u0000\u0000\u0302\u0303\u0001\u0000\u0000\u0000"+
		"\u0303\u0305\u0005N\u0000\u0000\u0304\u02ff\u0001\u0000\u0000\u0000\u0305"+
		"\u0308\u0001\u0000\u0000\u0000\u0306\u0304\u0001\u0000\u0000\u0000\u0306"+
		"\u0307\u0001\u0000\u0000\u0000\u0307\u0316\u0001\u0000\u0000\u0000\u0308"+
		"\u0306\u0001\u0000\u0000\u0000\u0309\u030b\u0005N\u0000\u0000\u030a\u0309"+
		"\u0001\u0000\u0000\u0000\u030b\u030c\u0001\u0000\u0000\u0000\u030c\u030a"+
		"\u0001\u0000\u0000\u0000\u030c\u030d\u0001\u0000\u0000\u0000\u030d\u0314"+
		"\u0001\u0000\u0000\u0000\u030e\u0310\u0005G\u0000\u0000\u030f\u030e\u0001"+
		"\u0000\u0000\u0000\u0310\u0311\u0001\u0000\u0000\u0000\u0311\u030f\u0001"+
		"\u0000\u0000\u0000\u0311\u0312\u0001\u0000\u0000\u0000\u0312\u0314\u0001"+
		"\u0000\u0000\u0000\u0313\u030a\u0001\u0000\u0000\u0000\u0313\u030f\u0001"+
		"\u0000\u0000\u0000\u0314\u0316\u0001\u0000\u0000\u0000\u0315\u02fc\u0001"+
		"\u0000\u0000\u0000\u0315\u0313\u0001\u0000\u0000\u0000\u0316\u0317\u0001"+
		"\u0000\u0000\u0000\u0317\u0315\u0001\u0000\u0000\u0000\u0317\u0318\u0001"+
		"\u0000\u0000\u0000\u0318?\u0001\u0000\u0000\u0000\u0319\u0328\u0006 \uffff"+
		"\uffff\u0000\u031a\u031b\u0005G\u0000\u0000\u031b\u031f\u0003<\u001e\u0000"+
		"\u031c\u031e\u0005N\u0000\u0000\u031d\u031c\u0001\u0000\u0000\u0000\u031e"+
		"\u0321\u0001\u0000\u0000\u0000\u031f\u031d\u0001\u0000\u0000\u0000\u031f"+
		"\u0320\u0001\u0000\u0000\u0000\u0320\u0322\u0001\u0000\u0000\u0000\u0321"+
		"\u031f\u0001\u0000\u0000\u0000\u0322\u0323\u0006 \uffff\uffff\u0000\u0323"+
		"\u0329\u0001\u0000\u0000\u0000\u0324\u0325\u0005G\u0000\u0000\u0325\u0326"+
		"\u0003\u0014\n\u0000\u0326\u0327\u0006 \uffff\uffff\u0000\u0327\u0329"+
		"\u0001\u0000\u0000\u0000\u0328\u031a\u0001\u0000\u0000\u0000\u0328\u0324"+
		"\u0001\u0000\u0000\u0000\u0329A\u0001\u0000\u0000\u0000\u032a\u032e\u0006"+
		"!\uffff\uffff\u0000\u032b\u032d\u0005G\u0000\u0000\u032c\u032b\u0001\u0000"+
		"\u0000\u0000\u032d\u0330\u0001\u0000\u0000\u0000\u032e\u032c\u0001\u0000"+
		"\u0000\u0000\u032e\u032f\u0001\u0000\u0000\u0000\u032f\u0331\u0001\u0000"+
		"\u0000\u0000\u0330\u032e\u0001\u0000\u0000\u0000\u0331\u0332\u0003\n\u0005"+
		"\u0000\u0332\u0333\u0006!\uffff\uffff\u0000\u0333C\u0001\u0000\u0000\u0000"+
		"\u0334\u0336\u0007\u0000\u0000\u0000\u0335\u0334\u0001\u0000\u0000\u0000"+
		"\u0336\u0339\u0001\u0000\u0000\u0000\u0337\u0335\u0001\u0000\u0000\u0000"+
		"\u0337\u0338\u0001\u0000\u0000\u0000\u0338\u033a\u0001\u0000\u0000\u0000"+
		"\u0339\u0337\u0001\u0000\u0000\u0000\u033a\u033b\u0005\f\u0000\u0000\u033b"+
		"\u033c\u0005\u0019\u0000\u0000\u033c\u033d\u0003\n\u0005\u0000\u033d\u033e"+
		"\u0005\u001a\u0000\u0000\u033e\u033f\u0003>\u001f\u0000\u033f\u0340\u0006"+
		"\"\uffff\uffff\u0000\u0340\u034b\u0006\"\uffff\uffff\u0000\u0341\u0343"+
		"\u0005G\u0000\u0000\u0342\u0341\u0001\u0000\u0000\u0000\u0343\u0346\u0001"+
		"\u0000\u0000\u0000\u0344\u0342\u0001\u0000\u0000\u0000\u0344\u0345\u0001"+
		"\u0000\u0000\u0000\u0345\u0347\u0001\u0000\u0000\u0000\u0346\u0344\u0001"+
		"\u0000\u0000\u0000\u0347\u0348\u0005\t\u0000\u0000\u0348\u0349\u0003<"+
		"\u001e\u0000\u0349\u034a\u0006\"\uffff\uffff\u0000\u034a\u034c\u0001\u0000"+
		"\u0000\u0000\u034b\u0344\u0001\u0000\u0000\u0000\u034b\u034c\u0001\u0000"+
		"\u0000\u0000\u034cE\u0001\u0000\u0000\u0000\u034d\u034e\u0005\u0017\u0000"+
		"\u0000\u034e\u034f\u0005\u0019\u0000\u0000\u034f\u0350\u0003\n\u0005\u0000"+
		"\u0350\u0351\u0005\u001a\u0000\u0000\u0351\u0352\u0003<\u001e\u0000\u0352"+
		"\u0353\u0006#\uffff\uffff\u0000\u0353\u0364\u0001\u0000\u0000\u0000\u0354"+
		"\u0355\u0005\u0007\u0000\u0000\u0355\u0356\u0003<\u001e\u0000\u0356\u0357"+
		"\u0005\u0017\u0000\u0000\u0357\u0358\u0005\u0019\u0000\u0000\u0358\u0359"+
		"\u0003\n\u0005\u0000\u0359\u035a\u0005\u001a\u0000\u0000\u035a\u035b\u0006"+
		"#\uffff\uffff\u0000\u035b\u0364\u0001\u0000\u0000\u0000\u035c\u035d\u0005"+
		"\u000b\u0000\u0000\u035d\u035e\u0005\u0019\u0000\u0000\u035e\u035f\u0003"+
		"H$\u0000\u035f\u0360\u0005\u001a\u0000\u0000\u0360\u0361\u0003<\u001e"+
		"\u0000\u0361\u0362\u0006#\uffff\uffff\u0000\u0362\u0364\u0001\u0000\u0000"+
		"\u0000\u0363\u034d\u0001\u0000\u0000\u0000\u0363\u0354\u0001\u0000\u0000"+
		"\u0000\u0363\u035c\u0001\u0000\u0000\u0000\u0364G\u0001\u0000\u0000\u0000"+
		"\u0365\u036e\u0006$\uffff\uffff\u0000\u0366\u0367\u0003J%\u0000\u0367"+
		"\u0368\u0006$\uffff\uffff\u0000\u0368\u036f\u0001\u0000\u0000\u0000\u0369"+
		"\u036a\u0003\n\u0005\u0000\u036a\u036b\u0006$\uffff\uffff\u0000\u036b"+
		"\u036d\u0001\u0000\u0000\u0000\u036c\u0369\u0001\u0000\u0000\u0000\u036c"+
		"\u036d\u0001\u0000\u0000\u0000\u036d\u036f\u0001\u0000\u0000\u0000\u036e"+
		"\u0366\u0001\u0000\u0000\u0000\u036e\u036c\u0001\u0000\u0000\u0000\u036f"+
		"\u0370\u0001\u0000\u0000\u0000\u0370\u0374\u00055\u0000\u0000\u0371\u0372"+
		"\u0003L&\u0000\u0372\u0373\u0006$\uffff\uffff\u0000\u0373\u0375\u0001"+
		"\u0000\u0000\u0000\u0374\u0371\u0001\u0000\u0000\u0000\u0374\u0375\u0001"+
		"\u0000\u0000\u0000\u0375\u0376\u0001\u0000\u0000\u0000\u0376\u037a\u0005"+
		"5\u0000\u0000\u0377\u0378\u0003L&\u0000\u0378\u0379\u0006$\uffff\uffff"+
		"\u0000\u0379\u037b\u0001\u0000\u0000\u0000\u037a\u0377\u0001\u0000\u0000"+
		"\u0000\u037a\u037b\u0001\u0000\u0000\u0000\u037bI\u0001\u0000\u0000\u0000"+
		"\u037c\u037d\u0003\u0016\u000b\u0000\u037d\u0381\u0006%\uffff\uffff\u0000"+
		"\u037e\u037f\u0003\u001a\r\u0000\u037f\u0380\u0006%\uffff\uffff\u0000"+
		"\u0380\u0382\u0001\u0000\u0000\u0000\u0381\u037e\u0001\u0000\u0000\u0000"+
		"\u0381\u0382\u0001\u0000\u0000\u0000\u0382K\u0001\u0000\u0000\u0000\u0383"+
		"\u0384\u0003\n\u0005\u0000\u0384\u038b\u0006&\uffff\uffff\u0000\u0385"+
		"\u0386\u00056\u0000\u0000\u0386\u0387\u0003\n\u0005\u0000\u0387\u0388"+
		"\u0006&\uffff\uffff\u0000\u0388\u038a\u0001\u0000\u0000\u0000\u0389\u0385"+
		"\u0001\u0000\u0000\u0000\u038a\u038d\u0001\u0000\u0000\u0000\u038b\u0389"+
		"\u0001\u0000\u0000\u0000\u038b\u038c\u0001\u0000\u0000\u0000\u038cM\u0001"+
		"\u0000\u0000\u0000\u038d\u038b\u0001\u0000\u0000\u0000\u038e\u03a9\u0006"+
		"\'\uffff\uffff\u0000\u038f\u0391\u0005\u0005\u0000\u0000\u0390\u0392\u0005"+
		"N\u0000\u0000\u0391\u0390\u0001\u0000\u0000\u0000\u0392\u0393\u0001\u0000"+
		"\u0000\u0000\u0393\u0391\u0001\u0000\u0000\u0000\u0393\u0394\u0001\u0000"+
		"\u0000\u0000\u0394\u0395\u0001\u0000\u0000\u0000\u0395\u03aa\u0006\'\uffff"+
		"\uffff\u0000\u0396\u0398\u0005\u0002\u0000\u0000\u0397\u0399\u0005N\u0000"+
		"\u0000\u0398\u0397\u0001\u0000\u0000\u0000\u0399\u039a\u0001\u0000\u0000"+
		"\u0000\u039a\u0398\u0001\u0000\u0000\u0000\u039a\u039b\u0001\u0000\u0000"+
		"\u0000\u039b\u039c\u0001\u0000\u0000\u0000\u039c\u03aa\u0006\'\uffff\uffff"+
		"\u0000\u039d\u039e\u0005\u000f\u0000\u0000\u039e\u03a2\u0006\'\uffff\uffff"+
		"\u0000\u039f\u03a0\u0003\n\u0005\u0000\u03a0\u03a1\u0006\'\uffff\uffff"+
		"\u0000\u03a1\u03a3\u0001\u0000\u0000\u0000\u03a2\u039f\u0001\u0000\u0000"+
		"\u0000\u03a2\u03a3\u0001\u0000\u0000\u0000\u03a3\u03a5\u0001\u0000\u0000"+
		"\u0000\u03a4\u03a6\u0005N\u0000\u0000\u03a5\u03a4\u0001\u0000\u0000\u0000"+
		"\u03a6\u03a7\u0001\u0000\u0000\u0000\u03a7\u03a5\u0001\u0000\u0000\u0000"+
		"\u03a7\u03a8\u0001\u0000\u0000\u0000\u03a8\u03aa\u0001\u0000\u0000\u0000"+
		"\u03a9\u038f\u0001\u0000\u0000\u0000\u03a9\u0396\u0001\u0000\u0000\u0000"+
		"\u03a9\u039d\u0001\u0000\u0000\u0000\u03aaO\u0001\u0000\u0000\u0000\\"+
		"T^cjry\u0080\u0086\u008d\u0092\u00a1\u00b9\u00c4\u00c6\u00d0\u00de\u00ec"+
		"\u00f5\u015f\u0161\u0163\u016e\u017d\u018e\u01a6\u01ab\u01b3\u01bf\u01cc"+
		"\u01d6\u01df\u01f7\u01ff\u0205\u020b\u0218\u0220\u022c\u022f\u0231\u0239"+
		"\u023b\u023f\u0249\u0254\u0256\u025f\u0267\u0271\u0276\u027e\u0289\u028b"+
		"\u028e\u0297\u02a1\u02a4\u02a6\u02b2\u02b6\u02bc\u02c4\u02cb\u02d4\u02e1"+
		"\u02f2\u02f9\u0301\u0306\u030c\u0311\u0313\u0315\u0317\u031f\u0328\u032e"+
		"\u0337\u0344\u034b\u0363\u036c\u036e\u0374\u037a\u0381\u038b\u0393\u039a"+
		"\u03a2\u03a7\u03a9";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}