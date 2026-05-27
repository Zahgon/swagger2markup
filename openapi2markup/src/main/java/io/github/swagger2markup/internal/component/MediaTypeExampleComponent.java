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
import io.github.swagger2markup.adoc.ast.impl.ParagraphBlockImpl;
import io.github.swagger2markup.extension.MarkupComponent;
import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.StructuralNode;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.DELIMITER_BLOCK;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.LINE_SEPARATOR;
import static io.github.swagger2markup.config.OpenAPILabels.LABEL_EXAMPLE;

public class MediaTypeExampleComponent extends MarkupComponent<StructuralNode, MediaTypeExampleComponent.Parameters, StructuralNode> {

    public MediaTypeExampleComponent(OpenAPI2MarkupConverter.OpenAPIContext context) {
        super(context);
    }

    public static MediaTypeExampleComponent.Parameters parameters(Object example) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StructuralNode apply(StructuralNode node, Object example) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StructuralNode apply(StructuralNode node, MediaTypeExampleComponent.Parameters parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Parameters {

        private final Object example;

        public Parameters(Object example) {
            this.example = example;
        }
    }
}
