package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.Title;

public class TitleImpl implements Title {

    private final String main;

    private final String subtitle;

    public TitleImpl(String main, String subtitle) {
        this.main = main;
        this.subtitle = subtitle;
    }

    @Override
    public String getMain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSubtitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCombined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSanitized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
