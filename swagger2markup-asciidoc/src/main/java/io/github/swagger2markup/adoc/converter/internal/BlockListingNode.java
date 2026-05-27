package io.github.swagger2markup.adoc.converter.internal;

import org.asciidoctor.ast.Block;
import java.util.List;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.*;

public class BlockListingNode extends ParagraphAttributes {

    final private Block node;

    public BlockListingNode(Block node) {
        super(node);
        this.node = node;
    }

    @Override
    public String processAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void attrsToString(StringBuilder sb, List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
