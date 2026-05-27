package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.ContentNode;

public class IconNode extends NodeAttributes {

    final private String alt;

    public IconNode(ContentNode node) {
        super(node.getAttributes());
        alt = pop("alt", "default-alt");
    }

    public String getAlt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void processPositionalAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void processAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    String processAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
