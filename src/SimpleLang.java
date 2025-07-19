import main.ast.nodes.Program;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import main.visitor.IndentRewriter;
import main.visitor.TestVisitor;
import main.visitor.typeAnalyzer.TypeAnalyzer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class SimpleLang {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.err.println("Usage: java main.SimpleLang <source-file>");
            System.exit(1);
        }

        CharStream reader = CharStreams.fromFileName(args[0]);
        SimpleLangLexer simpleLangLexer = new SimpleLangLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(simpleLangLexer);
        SimpleLangParser parser = new SimpleLangParser(tokens);
        Program program = parser.program().programRet;
        IndentRewriter indentRewriter = new IndentRewriter();
        indentRewriter.visit(program);

        // NameAnalyzer na = new NameAnalyzer();
        // na.analyze(program);
        //
        // if (!na.errors.isEmpty()) {
        // for (String error : na.errors) {
        // System.out.println(error);
        // }
        // return;
        // }

        // Type Analysis Phase
        TypeAnalyzer typeAnalyzer = new TypeAnalyzer();
        typeAnalyzer.analyze(program);

        System.err.println("DEBUG: Found " + typeAnalyzer.getErrors().size() + " type errors");

        if (!typeAnalyzer.getErrors().isEmpty()) {
            for (String error : typeAnalyzer.getErrors()) {
                System.out.println(error);
            }
            return;
        }

        TestVisitor testVisitor = new TestVisitor();
        testVisitor.visit(program);
    }
}
