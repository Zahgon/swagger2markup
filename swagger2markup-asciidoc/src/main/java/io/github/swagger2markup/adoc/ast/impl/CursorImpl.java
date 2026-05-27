package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.Cursor;

public class CursorImpl implements Cursor {

    private int lineno;

    public CursorImpl() {
    }

    @Override
    public int getLineNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
