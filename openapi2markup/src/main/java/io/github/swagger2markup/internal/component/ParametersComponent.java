/*
 * Copyright 2017 Robert Winkler
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.swagger2markup.internal.component;

import io.github.swagger2markup.OpenAPI2MarkupConverter;
import io.github.swagger2markup.adoc.ast.impl.TableImpl;
import io.github.swagger2markup.extension.MarkupComponent;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.ast.Table;
import java.util.*;
import java.util.stream.Collectors;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.LINE_SEPARATOR;
import static io.github.swagger2markup.config.OpenAPILabels.*;
import static io.github.swagger2markup.internal.helper.OpenApiHelpers.*;

public class ParametersComponent extends MarkupComponent<StructuralNode, ParametersComponent.Parameters, StructuralNode> {

    private final SchemaComponent schemaComponent;

    public ParametersComponent(OpenAPI2MarkupConverter.OpenAPIContext context) {
        super(context);
        this.schemaComponent = new SchemaComponent(context);
    }

    public static ParametersComponent.Parameters parameters(Map<String, Parameter> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ParametersComponent.Parameters parameters(List<Parameter> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StructuralNode apply(StructuralNode parent, List<Parameter> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StructuralNode apply(StructuralNode parent, Map<String, Parameter> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StructuralNode apply(StructuralNode parent, ParametersComponent.Parameters componentParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Document getParameterNameDocument(Table table, Parameter parameter) {
        String documentContent = boldUnconstrained(parameter.getName()) + " +" + LINE_SEPARATOR + requiredIndicator(parameter.getRequired(), labels.getLabel(LABEL_REQUIRED), labels.getLabel(LABEL_OPTIONAL));
        return generateInnerDoc(table, documentContent);
    }

    public static class Parameters {

        private final Map<String, Parameter> parameters;

        public Parameters(Map<String, Parameter> parameters) {
            this.parameters = parameters;
        }
    }
}
