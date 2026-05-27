package io.github.swagger2markup.model;

/**
 * Parameter wrapper for Schema parameter model
 */
public class Parameter {

    private String name;

    private String in;

    public Parameter(String name, String in) {
        this.name = name;
        this.in = in;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
