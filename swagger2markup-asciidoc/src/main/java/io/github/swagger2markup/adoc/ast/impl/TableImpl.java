package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.*;

public class TableImpl extends StructuralNodeImpl implements Table {

    public static final String OPTION_UNBREAKABLE = "unbreakable";

    public static final String OPTION_BREAKABLE = "breakable";

    private Logger logger = LoggerFactory.getLogger(getClass());

    public static final String CONTEXT = "table";

    private static final String FRAME_ATTR = "frame";

    private static final String GRID_ATTR = "grid";

    private RowList headerRows;

    private RowList bodyRows;

    private RowList footerRows;

    private List<Column> columns = new ArrayList<>();

    public TableImpl(StructuralNode parent) {
        this(parent, new HashMap<>(), new ArrayList<>());
    }

    public TableImpl(StructuralNode parent, Map<String, Object> attributes, List<String> roles) {
        this(parent, attributes, roles, calculateLevel(parent));
    }

    public TableImpl(StructuralNode parent, Map<String, Object> attributes, List<String> roles, Integer level) {
        this(parent, attributes, roles, null, new ArrayList<>(), level, "", new ArrayList<>());
    }

    public TableImpl(StructuralNode parent, Map<String, Object> attributes, List<String> roles, Object content, List<StructuralNode> blocks, Integer level, String contentModel, List<String> subs) {
        super(parent, CONTEXT, attributes, roles, content, blocks, level, contentModel, subs);
        this.headerRows = new RowList(new ArrayList<>());
        this.bodyRows = new RowList(new ArrayList<>());
        this.footerRows = new RowList(new ArrayList<>());
    }

    @Override
    public boolean hasHeaderOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFrame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFrame(String frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getGrid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setGrid(String grid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Column> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderRow(Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderRow(List<Cell> cells) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderRow(String... documentContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RowImpl generateRow(Document... innerDocs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RowImpl generateRow(String... documentContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBodyRows(List<Row> rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRow(Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRow(List<Cell> cells) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RowImpl addRow(Document... documentContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RowImpl addRow(String... documentContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Row> getFooter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFooterRow(Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFooterRow(String... documentContents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void scanRowForColumns(Row row) {
        row.getCells().forEach(cell -> {
            Column column = cell.getColumn();
            int i = column.getColumnNumber() - 1;
            addColumnAt(column, i);
        });
    }

    private void addColumnAt(Column column, int i) {
        if (columns.size() >= i) {
            columns.add(i, column);
        } else {
            while (columns.size() < i) {
                columns.add(columns.size(), null);
            }
            columns.add(column);
        }
    }

    public void setFooterRow(List<Cell> cells) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class RowList extends AbstractList<Row> {

        private final List<Row> rubyArray;

        private RowList(List<Row> rubyArray) {
            this.rubyArray = rubyArray;
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean contains(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean add(Row row) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean retainAll(Collection<?> c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row get(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row set(int index, Row element) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void add(int index, Row element) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Row remove(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int indexOf(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int lastIndexOf(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static Integer calculateLevel(StructuralNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
