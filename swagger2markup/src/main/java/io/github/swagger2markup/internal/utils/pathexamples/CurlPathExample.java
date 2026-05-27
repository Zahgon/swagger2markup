package io.github.swagger2markup.internal.utils.pathexamples;

import io.github.swagger2markup.Swagger2MarkupConverter;
import io.github.swagger2markup.internal.resolver.DocumentResolver;
import io.github.swagger2markup.model.SwaggerPathOperation;
import java.util.Map;

/**
 * Date: 05/06/2020
 * Time: 01:44
 *
 * @author Klaus Schwartz &lt;mailto:klaus@eraga.net&gt;
 */
public class CurlPathExample extends UtilityPathExample {

    /**
     * @param context                    to get configurations and to use in ParameterAdapter
     * @param definitionDocumentResolver to use in ParameterAdapter
     * @param operation                  the Swagger Operation
     */
    public CurlPathExample(Swagger2MarkupConverter.SwaggerContext context, DocumentResolver definitionDocumentResolver, SwaggerPathOperation operation) {
        super(context, definitionDocumentResolver, operation);
        if (asciidocCodeLanguage == null)
            asciidocCodeLanguage = "bash";
    }

    @Override
    protected void generateRequest(String data, Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
