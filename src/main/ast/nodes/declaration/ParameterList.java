package main.ast.nodes.declaration;

import java.util.ArrayList;
import java.util.List;

public class ParameterList {
    private final List<ParameterDec> list = new ArrayList<>();

    /** Creates an empty list; you can add later. */
    public ParameterList() { }

    /** Creates a list with one initial parameter. */
    public ParameterList(ParameterDec first) {
        list.add(first);
    }

    /** Add a parameter at the end. */
    public void addParameterDec(ParameterDec p) {
        list.add(p);
    }

    /** Replace the entire parameter list. */
    public void setParameters(List<ParameterDec> newParams) {
        list.clear();
        if (newParams != null) {
            list.addAll(newParams);
        }
    }

    /** Access the live list (so callers can read or iterate). */
    public List<ParameterDec> getParameters() {
        return list;
    }
}
