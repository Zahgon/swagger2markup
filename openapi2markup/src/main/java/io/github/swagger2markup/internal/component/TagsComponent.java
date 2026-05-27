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
import io.github.swagger2markup.adoc.ast.impl.DescriptionListEntryImpl;
import io.github.swagger2markup.adoc.ast.impl.DescriptionListImpl;
import io.github.swagger2markup.adoc.ast.impl.ListItemImpl;
import io.github.swagger2markup.adoc.ast.impl.SectionImpl;
import io.github.swagger2markup.extension.MarkupComponent;
import io.swagger.v3.oas.models.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.Section;
import java.util.Collections;
import java.util.List;
import static io.github.swagger2markup.config.OpenAPILabels.SECTION_TITLE_TAGS;

public class TagsComponent extends MarkupComponent<Document, TagsComponent.Parameters, Document> {

    private final ExternalDocumentationComponent externalDocumentationComponent;

    public TagsComponent(OpenAPI2MarkupConverter.OpenAPIContext context) {
        super(context);
        this.externalDocumentationComponent = new ExternalDocumentationComponent(context);
    }

    public static TagsComponent.Parameters parameters(List<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Document apply(Document document, List<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Document apply(Document document, TagsComponent.Parameters parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Parameters {

        private final List<Tag> tags;

        public Parameters(List<Tag> tags) {
            this.tags = tags;
        }
    }
}
