package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.StructuralNode;
import java.util.ArrayList;
import java.util.List;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.*;

public class DelimitedBlockNode extends ParagraphAttributes {

    public DelimitedBlockNode(StructuralNode node) {
        super(node);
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
