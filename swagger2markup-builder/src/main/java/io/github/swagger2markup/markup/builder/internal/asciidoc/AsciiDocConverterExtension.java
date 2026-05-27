package io.github.swagger2markup.markup.builder.internal.asciidoc;

import org.pegdown.Extensions;
import org.pegdown.PegDownProcessor;
import org.pegdown.ast.RootNode;
import nl.jworks.markdown_to_asciidoc.Converter;
import nl.jworks.markdown_to_asciidoc.ToAsciiDocSerializer;

public class AsciiDocConverterExtension extends Converter {

    /**
     * Converts markdown to asciidoc.
     *
     * @param markdown the markdown source to convert
     * @param timeoutMills parsing timeout
     * @return asciidoc format
     */
    public static String convertMarkdownToAsciiDoc(String markdown, long timeoutMills) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
