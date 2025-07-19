package main.ast.nodes.declaration;

import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InitDeclaratorList {
    private final List<InitDeclarator> inits = new ArrayList<>();
    private int line;

    public InitDeclaratorList(InitDeclarator first) {
        inits.add(first);
    }

    /**
     * Add a single InitDeclarator to the list
     */
    public void addInitDeclarator(InitDeclarator init) {
        inits.add(init);
    }

    /**
     * Replace the entire list of InitDeclarators
     */
    public void setInitDeclarators(List<InitDeclarator> initList) {
        inits.clear();
        if (initList != null) {
            inits.addAll(initList);
        }
    }

    /**
     * Get the list of InitDeclarators
     */
    public List<InitDeclarator> getInitDeclarators() {
        return inits;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public int getLine() {
        return line;
    }

    @Override
    public String toString() {
        if (inits.isEmpty()) {
            return "";
        }
        // Join all declarators with commas
        return inits.stream()
                .map(InitDeclarator::toString)
                .collect(Collectors.joining(", "));  // comma + space for readability
    }

    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}