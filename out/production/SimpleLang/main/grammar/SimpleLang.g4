grammar SimpleLang;


@header{
    import main.ast.nodes.*;
    import main.ast.nodes.Stmt.*;
    import main.ast.nodes.expr.*;
    import main.ast.nodes.ExternalDeclaration.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.For.*;
}

@lexer::members {

    private int countIndentLevels(String txt) {
        int level = 0, i = 0, n = txt.length();
        while (i < n) {
            if (txt.charAt(i) == '\t') {
                level++; i++;
            } else if (i+4 <= n
                 && txt.charAt(i)==' '
                 && txt.charAt(i+1)==' '
                 && txt.charAt(i+2)==' '
                 && txt.charAt(i+3)==' ') {
                level++; i += 4;
            } else {
                i++;
            }
        }

        return level;
    }
}




program returns [Program programRet]
    : {$programRet = new Program();} (id = translationUnit {$programRet.setTranslationUnit($id.translationUnitRet);})? EOF ;

translationUnit returns [TranslationUnit translationUnitRet]
    : {$translationUnitRet = new TranslationUnit();} (id = externalDeclaration
        {$translationUnitRet.addExternalDeclaration($id.externalDeclarationRet);})+ ;

externalDeclaration returns [ExternalDeclaration externalDeclarationRet]
    : ('    '|'/t'|Newline)*   a = functionDefinition  ('    '|'/t'|Newline)*
        {
            $externalDeclarationRet = new ExternalDeclaration();
            $externalDeclarationRet.setFunctionDefinition($a.functionDefinitionRet);
        }

    | ('    '|'/t'|Newline)*   b = declaration  ('    '|'/t'|Newline)*
        {
            $externalDeclarationRet = new ExternalDeclaration();
            $externalDeclarationRet.setDeclaration($b.declarationRet);
            $externalDeclarationRet.setLine($b.declarationRet.getLine());
        }
    | {$externalDeclarationRet = new ExternalDeclaration();} Semi ; // stray ;

functionDefinition
    returns [FunctionDefinition functionDefinitionRet]
  : { $functionDefinitionRet = new FunctionDefinition(); }

    ( ds=declarationSpecifiers
      { $functionDefinitionRet.setDecSpecifiers($ds.declarationSpecifiersRet); }
    )?

    d=declarator
      {
        $functionDefinitionRet.setDeclarator($d.declaratorRet);
        $functionDefinitionRet.setLine($d.declaratorRet.getLine());
      }

    ( dl=declarationList
      { $functionDefinitionRet.setDecList($dl.decListRet); }
    )?

    ( Indent | Newline )*

    c=compoundStatement
      { $functionDefinitionRet.setCompoundStmt($c.compoundStmtRet); }

    End
  ;



declarationList
    returns [DecList decListRet]
  :  { $decListRet = new DecList(); }

     first=declaration
     {
       $decListRet.addDeclaration($first.declarationRet);
       $decListRet.setLine($first.declarationRet.getLine());
     }

     ( d=declaration
       {
         $decListRet.addDeclaration($d.declarationRet);
       }
     )*
  ;

expression returns [Expr exprRet]
  : id=Identifier {
      // pass the real token into your AST node
      $exprRet = new Identifier($id);
    }
  | c=Constant {
      // similarly, if Constant has a (Token) constructor:
      $exprRet = new Constant($c.getText());
    }
  | c=Constant
    {
      $exprRet = new Constant($c.getText());
      $exprRet.setLine($c.getLine());
    }
  // ← replace the old `StringLiteral+` alt with this:
  | str=StringLiteral
    {
      // build a string‐literal AST node, not an Identifier
      $exprRet = new Literal($str.getText());
      $exprRet.setLine($str.getLine());
    }
  | LeftParen e=expression
    {
      $exprRet = $e.exprRet;
      $exprRet.notFirst();
    } RightParen
  | LeftParen t = typeName RightParen LeftBrace i = initializerList {$exprRet = new TIExpr($t.typeNameRet, $i.initializerListRet);} Comma? RightBrace
  | e1 = expression LeftBracket e2 = expression RightBracket {$exprRet = new ArrayIndexing($e1.exprRet, $e2.exprRet);  $e1.exprRet.notFirst(); $e2.exprRet.notFirst();}                               // Array indexing
  | fe=expression lp=LeftParen fa=argumentExpressionList rp=RightParen
    {
      $exprRet = new FuncCall(
        $fe.exprRet,         // the function expression
        $fa.argExprRet,      // the parsed ArgExpr
        $lp                  // the Token for '(' gives you line/column
      );
      $exprRet.setLine($lp.getLine()); // Set line number explicitly
      $exprRet.notFirst();
    }

    // 2) call without arguments
  | fe=expression lp2=LeftParen rp2=RightParen
    {
      $exprRet = new FuncCall(
        $fe.exprRet,
        null                // no ArgExpr
//        $lp2                 // still record the '(' location
      );
      $exprRet.setLine($lp2.getLine()); // Set line number explicitly
      $exprRet.notFirst();
    }

  | ue = expression pp = PlusPlus  {$exprRet = new UnaryExpr($ue.exprRet, $pp.text); $exprRet.setLine($pp.getLine());  $ue.exprRet.notFirst();}                                                         // Postfix increment
  | ue2 = expression mm = MinusMinus {$exprRet = new UnaryExpr($ue2.exprRet, $mm.text); $exprRet.setLine($mm.getLine());   $ue2.exprRet.notFirst();}                                                         // Postfix decrement
  | {PrefixExpr pe = new PrefixExpr();} (pp = PlusPlus {pe.addOp($pp.text);} | mm = MinusMinus {pe.addOp($mm.text);} | s = Sizeof {pe.addOp($s.text);})* (                                          // Prefix operators (zero or more)
         id = Identifier {pe.setIdentifier($id.text);}
       | c = Constant {pe.setConstant($c.text);}
       | StringLiteral+
       | LeftParen e = expression RightParen {pe.setExpr($e.exprRet); $e.exprRet.notFirst();}
       | LeftParen t = typeName RightParen LeftBrace i = initializerList
            {
            pe.setTIExpr(new TIExpr($t.typeNameRet, $i.initializerListRet));
            }     Comma? RightBrace
       | u = unaryOperator c1 = castExpression
            {
            pe.setUnaryOp($u.unaryOpRet);
            pe.setCastExpr($c1.castExprRet);
            $c1.castExprRet.getExpr().notFirst();
            }
       | Sizeof LeftParen t1 = typeName {pe.setTypeName($t1.typeNameRet); } RightParen
    ) {$exprRet = pe;}
  | LeftParen t = typeName RightParen ce = castExpression  {$exprRet = new ExprCast($t.typeNameRet, $ce.castExprRet);}                                // Cast expression
  | e1 = expression op = (Star | Div | Mod) e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                     // Multiplicative
  | e1 = expression op = (Plus | Minus) e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                          // Additive
  | e1 = expression op = (LeftShift | RightShift) e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                               // Shift
  | e1 = expression op = (Less | Greater | LessEqual | GreaterEqual) e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}            // Relational
  | e1 = expression op = (Equal | NotEqual) e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                     // Equality
  | e1 = expression op = And e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                                    // Bitwise AND
  | e1 = expression op = Xor e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                                    // Bitwise XOR
  | e1 = expression op = Or e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                                     // Bitwise OR
  | e1 = expression op = AndAnd e2 = expression  {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                                // Logical AND
  | e1 = expression op = OrOr e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $op.text); $exprRet.setLine($op.getLine());}                                                   // Logical OR
  | e1 = expression q = Question e2 = expression Colon e3 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst(); $e3.exprRet.notFirst();} {$exprRet = new CondExpr($e1.exprRet, $e2.exprRet, $e3.exprRet); $exprRet.setLine($q.getLine());}                               // Conditional operator
  | e1 = expression a = assignmentOperator e2 = expression {$e1.exprRet.notFirst(); $e2.exprRet.notFirst();} {$exprRet = new BinaryExpr($e1.exprRet, $e2.exprRet, $a.assignmentOpRet); $exprRet.setLine($a.assignmentOpRet.getLine());}                                     // Assignment
  | e1 = expression {$exprRet = new CommaExpr($e1.exprRet); $e1.exprRet.notFirst();} (c = Comma e = expression {$exprRet.addExpr($e.exprRet); $e.exprRet.notFirst(); $exprRet.setLine($c.getLine());})+ ;                                              // Comma operator
// az in be paiin class zadam

argumentExpressionList returns [ArgExpr argExprRet]
  : e = expression {$argExprRet = new ArgExpr($e.exprRet);} (Comma e1 = expression {$argExprRet.addExpr($e1.exprRet);})* ;

unaryOperator returns [UnaryOperator unaryOpRet]
  : t = And {$unaryOpRet = new UnaryOperator($t.text);}
  | t = Star {$unaryOpRet = new UnaryOperator($t.text);}
  | t = Plus {$unaryOpRet = new UnaryOperator($t.text);}
  | t = Minus {$unaryOpRet = new UnaryOperator($t.text);}
  | t = Tilde {$unaryOpRet = new UnaryOperator($t.text);}
  | t = Not {$unaryOpRet = new UnaryOperator($t.text);} ;

castExpression returns [CastExpr castExprRet]
  : {$castExprRet = new CastExpr();} LeftParen t = typeName {$castExprRet.setTypeName($t.typeNameRet);}
        RightParen c = castExpression {$castExprRet.setCastExpr($c.castExprRet);}
  |  {$castExprRet = new CastExpr();} e = expression {$castExprRet.setExpr($e.exprRet);}
  | {$castExprRet = new CastExpr();} n = DigitSequence {$castExprRet.setNum($n.text);} ;

assignmentOperator returns [AssignmentOp assignmentOpRet]
  : t = Assign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = StarAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = DivAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = ModAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = PlusAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = MinusAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = LeftShiftAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = RightShiftAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = AndAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = XorAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());}
  | t = OrAssign {$assignmentOpRet = new AssignmentOp($t.text); $assignmentOpRet.setLine($t.getLine());} ;

declaration
    returns [Declaration declarationRet]
  :
      ( Indent
      | Newline
      )*

      d=declarationSpecifiers
      {
        // build the Declaration and record its “start” line
        $declarationRet = new Declaration($d.declarationSpecifiersRet);
        $declarationRet.setLine($d.declarationSpecifiersRet.getLine());

      }

      ( i=initDeclaratorList
        {
          $declarationRet.setInitDecList($i.initDeclaratorListRet);
        }
      )?

      Newline
  ;

declarationSpecifiers
    returns [DeclarationSpecifiers declarationSpecifiersRet]
  :  {
       $declarationSpecifiersRet = new DeclarationSpecifiers();
     }

     first=declarationSpecifier
     {
       $declarationSpecifiersRet.addDeclarationSpecifier($first.declarationSpecifierRet);
       $declarationSpecifiersRet.setLine($first.declarationSpecifierRet.getLine());
     }

     ( next=declarationSpecifier
       {
         $declarationSpecifiersRet.addDeclarationSpecifier($next.declarationSpecifierRet);
       }
     )*
  ;


declarationSpecifier
    returns [DeclarationSpecifier declarationSpecifierRet]
  :
    td=Typedef ts=typeSpecifier id=Identifier
    {
        // ۱) یک متغیر محلی از نوع TypedefSpecifier بساز
        TypedefSpecifier tspec = new TypedefSpecifier();
        // ۲) فقط روی tspec متدهای subclass را صدا بزن
        tspec.setAliasName($id.getText());
        tspec.setTypeSpecifier($ts.typeSpecifierRet);
        tspec.setLine($td.getLine());
                tspec.setRawType($td.getText());

        // ۳) در انتها مرجع برگشتی را به tspec بده
        $declarationSpecifierRet = tspec;
    }
  |  // بقیهٔ آلترناتیوها …
    ts2=typeSpecifier
    {
        $declarationSpecifierRet = new DeclarationSpecifier();
        $declarationSpecifierRet.setTypeSpecifier($ts2.typeSpecifierRet);
        $declarationSpecifierRet.setLine($ts2.typeSpecifierRet.getLine());
    }
  | c=Const
    {
        $declarationSpecifierRet = new ConstSpecifier($c);
        $declarationSpecifierRet.setLine($c.getLine());
    }
  ;

initDeclaratorList
    returns [InitDeclaratorList initDeclaratorListRet]
  :
    i=initDeclarator
    {
      $initDeclaratorListRet = new InitDeclaratorList($i.initDeclaratorRet);
      $initDeclaratorListRet.setLine($i.initDeclaratorRet.getLine());
    }

    ( Comma i1=initDeclarator
      {
        $initDeclaratorListRet.addInitDeclarator($i1.initDeclaratorRet);
      }
    )*
  ;
initDeclarator
    returns [InitDeclarator initDeclaratorRet]
  : d=declarator
      {
        // create the node…
        $initDeclaratorRet = new InitDeclarator($d.declaratorRet);
        // …and record the line of its Declarator
        $initDeclaratorRet.setLine($d.declaratorRet.getLine());
      }

    ( Assign i=initializer
      {
        $initDeclaratorRet.setInitializer($i.initializerRet);
      }
    )?
  ;

typeSpecifier returns [TypeSpecifier typeSpecifierRet]
  : t=Void     { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Char     { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Short    { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Int      { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Long     { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Float    { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Double   { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Signed   { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Unsigned { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Bool     { $typeSpecifierRet = new TypeSpecifier($t); }
  | t=Identifier { $typeSpecifierRet = new TypeSpecifier($t); }
  ;

specifierQualifierList
    returns [SpecifierQualifierList specifierQualifierListRet]
  :
    // 1) the very first typeSpecifier must seed the list
    t=typeSpecifier
    {
        // call the one‐arg ctor
        $specifierQualifierListRet = new SpecifierQualifierList($t.typeSpecifierRet);
    }

    // 2) zero or more qualifiers (e.g. const/volatile) go here if you have tokens for them.
    //    if you also support a "Const" AST node, you could wrap them similarly.
    (   Const
      { /* optionally: $specifierQualifierListRet.addQualifier($Const.text); */ }
    )*

    // 3) finally, optionally recurse to build the tail of the list
    ( s=specifierQualifierList
      {
        $specifierQualifierListRet.setSpecifierQualifierList(
            $s.specifierQualifierListRet
        );
      }
    )?
  ;

declarator returns [Declarator declaratorRet]
    : {$declaratorRet = new Declarator();} (p = pointer {$declaratorRet.setPointer($p.pointerRet);})?
        d = directDeclarator {$declaratorRet.setDirectDec($d.directDecRet); $declaratorRet.setLine($d.directDecRet.getLine());
        } ;


directDeclarator
    returns [DirectDec directDecRet]
  :
    id=Identifier
    {
      // build the DirectDec by passing the token to your Identifier constructor
      $directDecRet = new DirectDec(new Identifier($id));
    }
  | lp=LeftParen
    d=declarator
    rp=RightParen
    {
      $directDecRet = new DirectDec();
      $directDecRet.setDeclarator($d.declaratorRet);
      // no need for setIdentifier—this variant is a nested declarator
      $directDecRet.setLine($lp.getLine());
    }
  | d1=directDeclarator lb=LeftBracket
    {
      $directDecRet = new DirectDec();
      $directDecRet.setDirectDec($d1.directDecRet);
      $directDecRet.setLine($lb.getLine());
    }
    ( e=expression
      {
        $directDecRet.setExpr($e.exprRet);
      }
    )?
    rb=RightBracket
  | d2=directDeclarator lp2=LeftParen
    {
      $directDecRet = new DirectDec();
      $directDecRet.setDirectDec($d2.directDecRet);
      $directDecRet.setLine($lp2.getLine());
    }
    (
      p=parameterList
      {
        $directDecRet.setParameterList($p.parameterListRet);
      }
    | i=identifierList
      {
        $directDecRet.setIdentifierList($i.identifierListRet);
      }
    )?
    rp2=RightParen
  ;

pointer returns [Pointer pointerRet]
    : {$pointerRet = new Pointer();} ((Star) (Const+)?)+ ;

parameterList returns [ParameterList parameterListRet]
    : p = parameterDeclaration {$parameterListRet = new ParameterList($p.parameterDecRet);}
    (Comma p1 = parameterDeclaration {$parameterListRet.addParameterDec($p1.parameterDecRet);})* ;

parameterDeclaration returns [ParameterDec parameterDecRet]
    : d = declarationSpecifiers {$parameterDecRet = new ParameterDec($d.declarationSpecifiersRet);}
     (d2 = declarator {$parameterDecRet.setDeclarator($d2.declaratorRet);} | (a = abstractDeclarator {$parameterDecRet.setAbstractDec($a.abstractDecRet);})?) ;

identifierList returns [IdentifierList identifierListRet]
    : id = Identifier {$identifierListRet = new IdentifierList($id.text);}
    (Comma id1 = Identifier {$identifierListRet.addIdentifier($id1.text);})* ;

typeName returns [TypeName typeNameRet]
    : s = specifierQualifierList {$typeNameRet = new TypeName($s.specifierQualifierListRet);}
        (a = abstractDeclarator {$typeNameRet.setAbstractDec($a.abstractDecRet);})? ;

abstractDeclarator returns [AbstractDec abstractDecRet]
    : {$abstractDecRet = new AbstractDec();} p = pointer {$abstractDecRet.setPointer($p.pointerRet);}
    | {$abstractDecRet = new AbstractDec();} (p = pointer {$abstractDecRet.setPointer($p.pointerRet);})?
     d = directAbstractDeclarator {$abstractDecRet.setDirectAbsDec($d.directAbsDecRet);} ;

directAbstractDeclarator returns [DirectAbsDec directAbsDecRet]
    : {$directAbsDecRet = new DirectAbsDec();} LeftBracket (e = expression {$directAbsDecRet.setExpr($e.exprRet);})? RightBracket
    | {$directAbsDecRet = new DirectAbsDec();} LeftParen
     (a = abstractDeclarator {$directAbsDecRet.setAbstractDec($a.abstractDecRet);} |
     (p = parameterList {$directAbsDecRet.setParameterList($p.parameterListRet);})?) RightParen
    |  d = directAbstractDeclarator {$directAbsDecRet = new DirectAbsDec();} {$directAbsDecRet.setDirectAbsDec($d.directAbsDecRet);}
     LeftBracket (e = expression {$directAbsDecRet.setExpr($e.exprRet);})? RightBracket
    |  d = directAbstractDeclarator {$directAbsDecRet = new DirectAbsDec();} {$directAbsDecRet.setDirectAbsDec($d.directAbsDecRet);}
     LeftParen (p = parameterList {$directAbsDecRet.setParameterList($p.parameterListRet);})? RightParen ;

initializer returns [Initializer initializerRet]
    : {$initializerRet = new Initializer();} e = expression {$initializerRet.setExpr($e.exprRet);}
    | {$initializerRet = new Initializer();}
        LeftBrace i = initializerList {$initializerRet.setInitializerList($i.initializerListRet);} Comma? RightBrace ;

initializerList returns [InitializerList initializerListRet]
    : {$initializerListRet = new InitializerList();} (d = designation {$initializerListRet.addDesignation($d.designationRet);})?
     i = initializer {$initializerListRet.addInitializer($i.initializerRet);}
      (Comma (d1 = designation {$initializerListRet.addDesignation($d1.designationRet);})?
       i1 = initializer {$initializerListRet.addInitializer($i1.initializerRet);})* ;

designation returns [Designation designationRet]
    : {$designationRet = new Designation();} (d = designator {$designationRet.addDesignator($d.designatorRet);})+ Assign ;

designator returns [Designator designatorRet]
    : {$designatorRet = new Designator();} LeftBracket e = expression {$designatorRet.setExpr($e.exprRet);} RightBracket
    | Dot id = Identifier {$designatorRet.setLine($id.getLine());};

statement
    returns [Stmt stmtRet]
  :  c=compoundStatement
       {
         $stmtRet = $c.compoundStmtRet;
         $stmtRet.setLine($c.compoundStmtRet.getLine());
       }
  |  e=expressionStatement
       {
         $stmtRet = $e.exprStmtRet;
         $stmtRet.setLine($e.exprStmtRet.getLine());
       }
  |  s=selectionStatement
       {
         $stmtRet = $s.selectionStmtRet;
         $stmtRet.setLine($s.selectionStmtRet.getLine());
       }
  |  i=iterationStatement
       {
         $stmtRet = $i.iterStmtRet;
         $stmtRet.setLine($i.iterStmtRet.getLine());
       }
  |  j=jumpStatement
       {
         $stmtRet = $j.jumpStmtRet;
         $stmtRet.setLine($j.jumpStmtRet.getLine());
       }
  ;


compoundStatement returns [CompoundStmt compoundStmtRet]
    : {$compoundStmtRet = new CompoundStmt();} c=Colon  (Newline)*
     (   (b = blockItem {$compoundStmtRet.addBlockItem($b.blockItemRet);
     $compoundStmtRet.setLine($c.getLine());
     }  ('    '+ Newline)* | (Newline+ |TAB+) )+  )   ;


blockItem
  returns [BlockItem blockItemRet]
  : { $blockItemRet = new BlockItem(); }
    (
      t=TAB
      s=statement Newline*
      {
        $blockItemRet.setIndent(Integer.parseInt($t.getText()));
        $blockItemRet.setStmt($s.stmtRet);
        $blockItemRet.setLine($s.stmtRet.getLine());
      }
    |
      t=TAB
      d=declaration
      {
        $blockItemRet.setIndent(Integer.parseInt($t.getText()));
        $blockItemRet.setDeclaration($d.declarationRet);
        $blockItemRet.setLine($d.declarationRet.getLine());
      }
    )
  ;




expressionStatement returns [ExprStmt exprStmtRet]
    : {$exprStmtRet = new ExprStmt();} (TAB)*
    (e = expression {$exprStmtRet.setExpr($e.exprRet);
    $exprStmtRet.setLine($e.exprRet.getLine());
    })  ;

selectionStatement returns [SelectionStmt selectionStmtRet]
    : ('    '|'/t'|Newline)* i = If LeftParen e = expression RightParen s = compoundStatement {$selectionStmtRet = new SelectionStmt($e.exprRet, $s.compoundStmtRet);}
     {$selectionStmtRet.setLine($i.getLine());}
      ((TAB)* el = Else es = statement {$selectionStmtRet.setElseStmt($es.stmtRet); {$selectionStmtRet.setElseLine($el.getLine());}})? ;




iterationStatement returns [IterStmt iterStmtRet]
    : w = While LeftParen e = expression RightParen s = statement
     {
        $iterStmtRet = new IterStmt();
        $iterStmtRet.setExpr($e.exprRet);
        $iterStmtRet.setStmt($s.stmtRet);
        $iterStmtRet.setLine($w.getLine());
        $iterStmtRet.setType($w.text);
     }
    | Do s1 = statement w = While LeftParen e1 = expression RightParen
         {
            $iterStmtRet = new IterStmt();
            $iterStmtRet.setExpr($e1.exprRet);
            $iterStmtRet.setStmt($s1.stmtRet);
            $iterStmtRet.setLine($w.getLine());
            $iterStmtRet.setType($w.text);
         }
    | f2 = For LeftParen f = forCondition RightParen s2 = statement
         {
            $iterStmtRet = new IterStmt();
            $iterStmtRet.setForCondition($f.forConditionRet);
            $iterStmtRet.setStmt($s2.stmtRet);
            $iterStmtRet.setLine($f2.getLine());
            $iterStmtRet.setType($f2.text);
         }
    ;

forCondition returns [ForCondition forConditionRet]
    : {$forConditionRet = new ForCondition();}
        (fd = forDeclaration {$forConditionRet.setForDec($fd.forDecRet);} | (e = expression {$forConditionRet.setExpr($e.exprRet);})?)
         Semi (fe1 = forExpression {$forConditionRet.setForExpr1($fe1.forExprRet);})?
         Semi (fe2 = forExpression {$forConditionRet.setForExpr1($fe2.forExprRet);})? ;

forDeclaration returns [ForDec forDecRet]
    : d = declarationSpecifiers {$forDecRet = new ForDec($d.declarationSpecifiersRet);}
        (i = initDeclaratorList {$forDecRet.setInitDecList($i.initDeclaratorListRet);})? ;

forExpression returns [ForExpr forExprRet]
    : e = expression {$forExprRet = new ForExpr($e.exprRet);} (Comma a = expression {$forExprRet.addExpr($a.exprRet);})* ;

jumpStatement returns [JumpStmt jumpStmtRet]
    : {$jumpStmtRet = new JumpStmt();}
      ( (c=Continue Newline+ { $jumpStmtRet.setLine($c.getLine()); }) 
      | (b=Break Newline+ { $jumpStmtRet.setLine($b.getLine()); })
      | (r=Return { $jumpStmtRet.setLine($r.getLine()); }
         (e=expression { $jumpStmtRet.setReturnExpr($e.exprRet); })? Newline+)
      ) ;

Break                 : 'break'                 ;
Char                  : 'char'                  ;
Const                 : 'const'                 ;
Continue              : 'continue'              ;
End                   : 'end' ;
Do                    : 'do'                    ;
Double                : 'double'                ;
Else                  : 'else'                  ;
Float                 : 'float'                 ;
For                   : 'for'                   ;
If                    : 'if'                    ;
Int                   : 'int'                   ;
Long                  : 'long'                  ;
Return                : 'return'                ;
Short                 : 'short'                 ;
Signed                : 'signed'                ;
Sizeof                : 'sizeof'                ;
Switch                : 'switch'                ;
Typedef               : 'typedef'               ;
Unsigned              : 'unsigned'              ;
Void                  : 'void'                  ;
While                 : 'while'                 ;
Bool                  : 'bool'                  ;
LeftParen             : '('                     ;
RightParen            : ')'                     ;
LeftBracket           : '['                     ;
RightBracket          : ']'                     ;
LeftBrace             : '{'                     ;
RightBrace            : '}'                     ;
Less                  : '<'                     ;
LessEqual             : '<='                    ;
Greater               : '>'                     ;
GreaterEqual          : '>='                    ;
LeftShift             : '<<'                    ;
RightShift            : '>>'                    ;
Plus                  : '+'                     ;
PlusPlus              : '++'                     ;
Minus                 : '-'                     ;
MinusMinus            : '--'                     ;
Star                  : '*'                     ;
Div                   : '/'                     ;
Mod                   : '%'                     ;
And                   : '&'                     ;
Or                    : '|'                     ;
AndAnd                : '&&'                    ;
OrOr                  : '||'                    ;
Xor                   : '^'                     ;
Not                   : '!'                     ;
Tilde                 : '~'                     ;
Question              : '?'                     ;
Colon                 : ':'                     ;
Semi                  : ';'                     ;
Comma                 : ','                     ;
Assign                : '='                     ;
StarAssign            : '*='                    ;
DivAssign             : '/='                    ;
ModAssign             : '%='                    ;
PlusAssign            : '+='                    ;
MinusAssign           : '-='                    ;
LeftShiftAssign       : '<<='                   ;
RightShiftAssign      : '>>='                   ;
AndAssign             : '&='                    ;
XorAssign             : '^='                    ;
OrAssign              : '|='                    ;
Equal                 : '=='                    ;
NotEqual              : '!='                    ;
Arrow                 : '->'                    ;
Dot                   : '.'                     ;

Identifier
    : IdentifierNondigit (IdentifierNondigit | Digit)* ;


TAB
  : ( '    ' | '\t' )*
    {
      setText(Integer.toString(countIndentLevels(getText())));
    }
  ;


fragment IdentifierNondigit
    : Nondigit | UniversalCharacterName ;

fragment Nondigit
    : [a-zA-Z_] ;

fragment Digit
    : [0-9] ;

fragment UniversalCharacterName
    : '\\u' HexQuad | '\\U' HexQuad HexQuad ;

fragment HexQuad
    : HexadecimalDigit HexadecimalDigit HexadecimalDigit HexadecimalDigit ;

Constant
    : IntegerConstant | FloatingConstant | CharacterConstant ;

fragment IntegerConstant
    : DecimalConstant IntegerSuffix?
    | OctalConstant IntegerSuffix?
    | HexadecimalConstant IntegerSuffix?
    | BinaryConstant ;

fragment BinaryConstant
    : '0' [bB] [0-1]+ ;

fragment DecimalConstant
    : NonzeroDigit Digit* ;

fragment OctalConstant
    : '0' OctalDigit* ;

fragment HexadecimalConstant
    : HexadecimalPrefix HexadecimalDigit+ ;

fragment HexadecimalPrefix
    : '0' [xX] ;

fragment NonzeroDigit
    : [1-9] ;

fragment OctalDigit
    : [0-7] ;

fragment HexadecimalDigit
    : [0-9a-fA-F] ;

fragment IntegerSuffix
    : UnsignedSuffix LongSuffix? | UnsignedSuffix LongLongSuffix | LongSuffix UnsignedSuffix? | LongLongSuffix UnsignedSuffix? ;

fragment UnsignedSuffix
    : [uU] ;

fragment LongSuffix
    : [lL] ;

fragment LongLongSuffix
    : 'll' | 'LL' ;

fragment FloatingConstant
    : DecimalFloatingConstant | HexadecimalFloatingConstant ;

fragment DecimalFloatingConstant
    : FractionalConstant ExponentPart? FloatingSuffix? | DigitSequence ExponentPart FloatingSuffix? ;

fragment HexadecimalFloatingConstant
    : HexadecimalPrefix (HexadecimalFractionalConstant | HexadecimalDigitSequence) BinaryExponentPart FloatingSuffix? ;

fragment FractionalConstant
    : DigitSequence? Dot DigitSequence | DigitSequence Dot ;

fragment ExponentPart
    : [eE] Sign? DigitSequence ;

fragment Sign
    : [+-] ;

DigitSequence
    : Digit+ ;

fragment HexadecimalFractionalConstant
    : HexadecimalDigitSequence? Dot HexadecimalDigitSequence | HexadecimalDigitSequence Dot ;

fragment BinaryExponentPart
    : [pP] Sign? DigitSequence ;

fragment HexadecimalDigitSequence
    : HexadecimalDigit+ ;

fragment FloatingSuffix
    : [flFL] ;

fragment CharacterConstant
    : '\'' CCharSequence '\'' | 'L\'' CCharSequence '\''| 'u\'' CCharSequence '\'' | 'U\'' CCharSequence '\''
    ;

fragment CCharSequence
    : CChar+ ;

fragment CChar
    : ~['\\\r\n] | EscapeSequence ;

fragment EscapeSequence
    : SimpleEscapeSequence | OctalEscapeSequence | HexadecimalEscapeSequence | UniversalCharacterName ;

fragment SimpleEscapeSequence
    : '\\' ['"?abfnrtv\\] ;

fragment OctalEscapeSequence
    : '\\' OctalDigit OctalDigit? OctalDigit? ;

fragment HexadecimalEscapeSequence
    : '\\x' HexadecimalDigit+ ;

StringLiteral
    : EncodingPrefix? '"' SCharSequence? '"' ;

fragment EncodingPrefix
    : 'u8' | 'u' | 'U' | 'L' ;

fragment SCharSequence
    : SChar+ ;

fragment SChar
    : ~["\\\r\n] | EscapeSequence | '\\\n' | '\\\r\n' ;

MultiLineMacro
    : '#' (~[\n]*? '\\' '\r'? '\n')+ ~ [\n]+ -> channel(HIDDEN) ;

Directive
    : '#' ~[\n]* -> channel(HIDDEN) ;



Whitespace
    : [' ']+ -> channel(HIDDEN) ;

Newline
    : ('\r' '\n'? | '\n')  ;


BlockComment
    : '/*' .*? '*/' -> channel(HIDDEN) ;

LineComment
    : '//' ~[\r\n]* -> channel(HIDDEN) ;


 INDENT_SPACE : '    ' ;

 // match a single tab as one indent
 INDENT_TAB   : '\t'    ;


