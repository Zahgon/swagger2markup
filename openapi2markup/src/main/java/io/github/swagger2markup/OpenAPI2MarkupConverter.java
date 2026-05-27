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
package io.github.swagger2markup;

import io.github.swagger2markup.adoc.ast.impl.DocumentImpl;
import io.github.swagger2markup.config.OpenAPILabels;
import io.github.swagger2markup.config.builder.OpenAPI2MarkupConfigBuilder;
import io.github.swagger2markup.extension.OpenAPI2MarkupExtensionRegistry;
import io.github.swagger2markup.extension.builder.OpenAPI2MarkupExtensionRegistryBuilder;
import io.github.swagger2markup.internal.document.ComponentsDocument;
import io.github.swagger2markup.internal.document.OverviewDocument;
import io.github.swagger2markup.internal.document.PathsDocument;
import io.github.swagger2markup.internal.document.SecurityDocument;
import io.github.swagger2markup.utils.URIUtils;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.parser.OpenAPIV3Parser;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.asciidoctor.ast.Document;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class OpenAPI2MarkupConverter extends AbstractSchema2MarkupConverter<OpenAPI> {

    private final OverviewDocument overviewDocument;

    private final PathsDocument pathsDocument;

    private final ComponentsDocument componentsDocument;

    private final SecurityDocument securityDocument;

    private final OpenAPIContext openAPIContext;

    public OpenAPI2MarkupConverter(OpenAPIContext context) {
        super(context);
        this.openAPIContext = context;
        this.overviewDocument = new OverviewDocument(context);
        this.pathsDocument = new PathsDocument(context);
        this.componentsDocument = new ComponentsDocument(context);
        this.securityDocument = new SecurityDocument(context);
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder from a URI.
     *
     * @param swaggerUri the URI
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(URI swaggerUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder using a remote URL.
     *
     * @param swaggerURL the remote URL
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(URL swaggerURL) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder using a local Path.
     *
     * @param swaggerPath the local Path
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(Path swaggerPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder from a given Swagger model.
     *
     * @param openAPI the Swagger source.
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(OpenAPI openAPI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder from a given Swagger YAML or JSON String.
     *
     * @param swaggerString the Swagger YAML or JSON String.
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(String swaggerString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a OpenAPI2MarkupConverter.Builder from a given Swagger YAML or JSON reader.
     *
     * @param schemaReader the schema YAML or JSON reader.
     * @return a OpenAPI2MarkupConverter
     */
    public static Builder from(Reader schemaReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void toFolder(Path outputDirectory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void toFile(Path outputFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void toFileWithoutExtension(Path outputFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Document applyOverviewDocument() {
        return overviewDocument.apply(openAPIContext.createDocument(), OverviewDocument.parameters(openAPIContext.getSchema()));
    }

    private Document applyPathsDocument() {
        return pathsDocument.apply(openAPIContext.createDocument(), PathsDocument.parameters(openAPIContext.getSchema()));
    }

    private Document applyComponentsDocument() {
        return componentsDocument.apply(openAPIContext.createDocument(), ComponentsDocument.parameters(openAPIContext.getSchema().getComponents()));
    }

    private Document applySecurityDocument() {
        return securityDocument.apply(openAPIContext.createDocument(), SecurityDocument.parameters(openAPIContext.getSchema()));
    }

    private void writeToFile(Document document, Path path) {
        MarkupLanguage markupLanguage = openAPIContext.config.getMarkupLanguage();
        if (isMarkupLanguageSupported(markupLanguage)) {
            String fileExtension = markupLanguage.getFileNameExtensions().get(0);
            writeToFileWithoutExtension(document, path.resolveSibling(path.getFileName().toString() + fileExtension));
        } else {
            throw new RuntimeException("Given Markup language '" + markupLanguage + "' is not supported by " + getClass().getName());
        }
    }

    private boolean isMarkupLanguageSupported(MarkupLanguage markupLanguage) {
        return markupLanguage == MarkupLanguage.ASCIIDOC;
    }

    private void writeToFileWithoutExtension(Document document, Path file) {
        if (file.getParent() != null) {
            try {
                Files.createDirectories(file.getParent());
            } catch (IOException e) {
                throw new RuntimeException("Failed create directory", e);
            }
        }
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(document.convert());
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file", e);
        }
        if (logger.isInfoEnabled()) {
            logger.info("Markup document written to: {}", file);
        }
    }

    public static class OpenAPIContext extends Context<OpenAPI> {

        private OpenSchema2MarkupConfig config;

        private OpenAPI2MarkupExtensionRegistry extensionRegistry;

        public OpenAPIContext(OpenSchema2MarkupConfig config, OpenAPI2MarkupExtensionRegistry extensionRegistry, OpenAPI schema, URI swaggerLocation, Labels labels) {
            super(config, extensionRegistry, schema, swaggerLocation, labels);
            this.config = config;
            this.extensionRegistry = extensionRegistry;
        }

        @Override
        public OpenSchema2MarkupConfig getConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OpenAPI2MarkupExtensionRegistry getExtensionRegistry() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Document createDocument() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Builder {

        private final OpenAPI openAPI;

        private final URI schemaLocation;

        private OpenSchema2MarkupConfig config;

        private OpenAPI2MarkupExtensionRegistry extensionRegistry;

        /**
         * Creates a Builder from a remote URL.
         *
         * @param schemaUrl the remote URL
         */
        Builder(URL schemaUrl) {
            try {
                this.schemaLocation = schemaUrl.toURI();
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException("swaggerURL is in a wrong format", e);
            }
            this.openAPI = readSchema(schemaUrl.toString());
        }

        /**
         * Creates a Builder from a local Path.
         *
         * @param swaggerPath the local Path
         */
        Builder(Path swaggerPath) {
            this.schemaLocation = swaggerPath.toAbsolutePath().toUri();
            this.openAPI = readSchema(swaggerPath.toString());
        }

        /**
         * Creates a Builder using a given Swagger model.
         *
         * @param openAPI the Swagger source.
         */
        Builder(OpenAPI openAPI) {
            this.openAPI = openAPI;
            this.schemaLocation = null;
        }

        /**
         * Uses the SwaggerParser to read the Swagger source.
         *
         * @param schemaLocation the location of the Swagger source
         * @return the Swagger model
         */
        private OpenAPI readSchema(String schemaLocation) {
            OpenAPI openAPI = new OpenAPIV3Parser().read(schemaLocation);
            if (openAPI == null) {
                throw new IllegalArgumentException("Failed to read the schema");
            }
            return openAPI;
        }

        public Builder withConfig(OpenSchema2MarkupConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExtensionRegistry(OpenAPI2MarkupExtensionRegistry registry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public OpenAPI2MarkupConverter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void initExtensions(OpenAPIContext context) {
            extensionRegistry.getSwaggerModelExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getOverviewDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getDefinitionsDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getPathsDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getSecurityDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
        }

        private void applySwaggerExtensions(OpenAPIContext context) {
            extensionRegistry.getSwaggerModelExtensions().forEach(extension -> extension.apply(context.getSchema()));
        }
    }
}
