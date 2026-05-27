package io.github.swagger2markup.internal.utils.pathexamples;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.github.swagger2markup.Swagger2MarkupConverter;
import io.github.swagger2markup.internal.adapter.ParameterAdapter;
import io.github.swagger2markup.internal.resolver.DocumentResolver;
import io.github.swagger2markup.model.SwaggerPathOperation;
import io.swagger.models.parameters.Parameter;
import io.swagger.util.Json;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Date: 05/06/2020
 * Time: 03:34
 *
 * @author Klaus Schwartz &lt;mailto:klaus@eraga.net&gt;
 */
abstract public class UtilityPathExample extends BasicPathExample {

    Logger log = LoggerFactory.getLogger(this.getClass());

    protected String requestString;

    protected String data = null;

    protected Map<String, String> headerParameters;

    /**
     * @param context                    to get configurations and to use in ParameterAdapter
     * @param definitionDocumentResolver to use in ParameterAdapter
     * @param operation                  the Swagger Operation
     */
    public UtilityPathExample(Swagger2MarkupConverter.SwaggerContext context, DocumentResolver definitionDocumentResolver, SwaggerPathOperation operation) {
        super(context, definitionDocumentResolver, operation);
        List<Parameter> bodyParameters = operation.getOperation().getParameters().stream().filter(it -> it.getIn().equals("body")).collect(Collectors.toList());
        if (!bodyParameters.isEmpty()) {
            Parameter bodyParameter = bodyParameters.get(0);
            data = "{" + bodyParameter.getName() + "}";
        }
        //        operation.getOperation().getSecurity().forEach({ it->
        //
        //        });
        headerParameters = operation.getOperation().getParameters().stream().filter(it -> it.getIn().equals("header")).map(it -> new ParameterAdapter(context, operation, it, definitionDocumentResolver)).collect(Collectors.toMap(ParameterAdapter::getName, it -> "{" + it.getName() + "}"));
    }

    abstract protected void generateRequest(String data, Map<String, String> headerParameters);

    @Override
    public String getRequestString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateBodyParameterValue(Parameter parameter, Object example) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateHeaderParameterValue(Parameter parameter, Object example) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
