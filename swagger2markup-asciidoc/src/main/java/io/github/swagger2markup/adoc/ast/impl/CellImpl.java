package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.Cell;
import org.asciidoctor.ast.Column;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.Table;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CellImpl extends ContentNodeImpl implements Cell {

    private final int colspan;

    private final int rowspan;

    private String text;

    private String style;

    private Document innerDocument;

    public CellImpl(Column parent, String text) {
        this(parent, "table_cell", new HashMap<>(), new ArrayList<>(), 0, 0);
        this.text = text;
    }

    public CellImpl(Column parent, Document innerDocument) {
        this(parent, "table_cell", new HashMap<>(), new ArrayList<>(), 0, 0);
        this.innerDocument = innerDocument;
    }

    public CellImpl(Column parent, String context, Map<String, Object> attributes, List<String> roles, int colspan, int rowspan) {
        super(parent, context, attributes, roles);
        this.colspan = colspan;
        this.rowspan = rowspan;
    }

    @Override
    public Column getColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getColspan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRowspan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSource(String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    @Override
    public Document getInnerDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInnerDocument(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
