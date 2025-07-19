package main.ast.nodes.declaration;
import java.util.ArrayList;
import java.util.List;


public class IdentifierList {
    private final List<String> ids = new ArrayList<>();
    public IdentifierList(String first){ ids.add(first); }
    public void addIdentifier(String id){ ids.add(id); }
    public List<String> getIdentifiers(){ return ids; }
}