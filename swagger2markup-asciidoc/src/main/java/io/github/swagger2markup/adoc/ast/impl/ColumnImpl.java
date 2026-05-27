package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.Table;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ColumnImpl extends ContentNodeImpl implements Column {

    private String style;

    private Number columnNumber = -1;

    private Number width = 0;

    public ColumnImpl(Table parent) {
        this(parent, "table_column", new HashMap<>(), new ArrayList<>());
    }

    public ColumnImpl(Table parent, String context, Map<String, Object> attributes, List<String> roles) {
        super(parent, context, attributes, roles);
    }

    @Override
    public String getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStyle(String style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table getTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColumnNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColumnNumber(Integer columnNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWidth(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table.HorizontalAlignment getHorizontalAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHorizontalAlignment(Table.HorizontalAlignment halign) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table.VerticalAlignment getVerticalAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVerticalAlignment(Table.VerticalAlignment valign) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
