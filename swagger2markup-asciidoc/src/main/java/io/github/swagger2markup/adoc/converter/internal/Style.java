package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;

public enum Style {

    ASCIIDOC("a"),
    EMPHASIS("e"),
    HEADER("h"),
    LITERAL("l"),
    MONOSPACED("m"),
    NONE("d"),
    STRONG("s"),
    VERSE("v");

    String shortHand;

    Style(String h) {
        this.shortHand = h;
    }

    public static Style fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Style fromName(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getShortHand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
