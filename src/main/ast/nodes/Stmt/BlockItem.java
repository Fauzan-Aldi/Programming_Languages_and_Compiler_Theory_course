package main.ast.nodes.Stmt;

import main.ast.nodes.declaration.Declaration;
import main.visitor.IVisitor;

public class BlockItem extends Stmt {

    private Stmt   stmt;
    private Declaration declaration;
    private int         indent;
    private String indentText;
    public void setIndent(int n)         { indent = n;


    }
    public int  getIndent()              { return indent; }
    public void setIndentText(String indentText) { this.indentText = indentText;
        System.out.println("indent = "+indentText);
    }


    public void setStmt(Stmt s)            { this.stmt = s; }
    public void setDeclaration(Declaration d)   { this.declaration = d; }

    public Stmt   getStmt()        { return stmt; }
    public Declaration getDeclaration() { return declaration; }
    @Override public <T>T accept(IVisitor<T> v){ return v.visit(this); }

}