package io.github.swagger2markup.adoc.converter.internal;

import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.StructuralNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

public class ParagraphAttributes extends NodeAttributes {

    public static final String OPTION_SUFFIX = "-option";

    private Logger logger = LoggerFactory.getLogger(getClass());

    public ParagraphAttributes(StructuralNode node) {
        super(node.getAttributes());
    }

    @Override
    public void processPositionalAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void processAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
