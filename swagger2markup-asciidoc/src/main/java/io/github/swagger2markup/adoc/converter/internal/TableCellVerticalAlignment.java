package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;

public enum TableCellVerticalAlignment {

    TOP(".<"), MIDDLE(".^"), BOTTOM(".>");

    String delimiter;

    TableCellVerticalAlignment(String s) {
        this.delimiter = s;
    }

    public static TableCellVerticalAlignment fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TableCellVerticalAlignment fromName(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
