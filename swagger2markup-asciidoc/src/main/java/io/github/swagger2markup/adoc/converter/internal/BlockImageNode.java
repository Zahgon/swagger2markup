package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.ContentNode;

public class BlockImageNode extends NodeAttributes {

    final private String target;

    public BlockImageNode(ContentNode node) {
        super(node.getAttributes());
        target = pop("target").replaceAll("\\s", "{sp}");
    }

    public String getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processPositionalAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void processAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String processAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
