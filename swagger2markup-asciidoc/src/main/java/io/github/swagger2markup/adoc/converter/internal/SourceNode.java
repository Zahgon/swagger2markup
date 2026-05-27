package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.Block;
import java.util.ArrayList;
import java.util.List;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.*;

public class SourceNode extends BlockListingNode {

    private List<String> sourceAttrs = new ArrayList<>();

    private final Block node;

    public SourceNode(Block node) {
        super(node);
        this.node = node;
    }

    @Override
    public void processPositionalAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String processAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
