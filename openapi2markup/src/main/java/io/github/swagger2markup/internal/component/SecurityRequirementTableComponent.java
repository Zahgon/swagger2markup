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
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.asciidoctor.ast.StructuralNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import static io.github.swagger2markup.config.OpenAPILabels.*;
import static io.github.swagger2markup.internal.helper.OpenApiHelpers.*;

public class SecurityRequirementTableComponent extends MarkupComponent<StructuralNode, SecurityRequirementTableComponent.Parameters, StructuralNode> {

    public SecurityRequirementTableComponent(OpenAPI2MarkupConverter.OpenAPIContext context) {
        super(context);
    }

    public static SecurityRequirementTableComponent.Parameters parameters(List<SecurityRequirement> securityRequirements, boolean addTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StructuralNode apply(StructuralNode document, List<SecurityRequirement> securityRequirements, boolean addTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StructuralNode apply(StructuralNode node, SecurityRequirementTableComponent.Parameters parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Parameters {

        private final List<SecurityRequirement> securityRequirements;

        private final boolean addTitle;

        public Parameters(List<SecurityRequirement> securityRequirements, boolean addTitle) {
            this.securityRequirements = securityRequirements;
            this.addTitle = addTitle;
        }
    }
}
