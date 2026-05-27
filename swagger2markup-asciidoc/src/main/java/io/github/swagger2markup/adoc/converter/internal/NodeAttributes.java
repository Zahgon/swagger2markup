package io.github.swagger2markup.adoc.converter.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.*;

abstract class NodeAttributes {

    public static final String TITLE = "title";

    final Map<String, Object> attributes;

    List<String> attrs = new ArrayList<>();

    NodeAttributes(Map<String, Object> attributes) {
        this.attributes = attributes;
    }

    public String pop(String... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String pop(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final public String toAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract void processPositionalAttributes();

    abstract void processAttributes();

    String processAsciiDocContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
