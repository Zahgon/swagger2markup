package io.github.swagger2markup.model;

import io.swagger.models.Operation;

public class SwaggerPathOperation extends PathOperation {

    private Operation operation;

    public SwaggerPathOperation(String httpMethod, String path, String id, String title, Operation operation) {
        super(httpMethod, path, id, title);
        this.operation = operation;
    }

    public Operation getOperation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
