package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;

public enum TableCellHorizontalAlignment {

    LEFT("<"), CENTER("^"), RIGHT(">");

    String delimiter;

    TableCellHorizontalAlignment(String s) {
        this.delimiter = s;
    }

    public static TableCellHorizontalAlignment fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TableCellHorizontalAlignment fromName(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
