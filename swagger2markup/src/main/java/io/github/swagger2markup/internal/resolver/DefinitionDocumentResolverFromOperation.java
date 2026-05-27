package io.github.swagger2markup.internal.resolver;

import io.github.swagger2markup.Swagger2MarkupConverter;
import java.io.File;
import static org.apache.commons.lang3.StringUtils.defaultString;

/**
 * Overrides definition document resolver functor for inter-document cross-references from operations files.
 * This implementation adapt the relative paths to definitions files
 */
public class DefinitionDocumentResolverFromOperation extends DefinitionDocumentResolverDefault {

    public DefinitionDocumentResolverFromOperation(Swagger2MarkupConverter.SwaggerContext context) {
        super(context);
    }

    public String apply(String definitionName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
