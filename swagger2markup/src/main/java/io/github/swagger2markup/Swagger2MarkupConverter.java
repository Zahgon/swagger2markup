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

import io.github.swagger2markup.builder.Swagger2MarkupConfigBuilder;
import io.github.swagger2markup.builder.Swagger2MarkupExtensionRegistryBuilder;
import io.github.swagger2markup.internal.document.DefinitionsDocument;
import io.github.swagger2markup.internal.document.OverviewDocument;
import io.github.swagger2markup.internal.document.PathsDocument;
import io.github.swagger2markup.internal.document.SecurityDocument;
import io.github.swagger2markup.markup.builder.LineSeparator;
import io.github.swagger2markup.markup.builder.MarkupDocBuilder;
import io.github.swagger2markup.markup.builder.MarkupDocBuilders;
import io.github.swagger2markup.markup.builder.MarkupLanguage;
import io.github.swagger2markup.spi.Swagger2MarkupExtensionRegistry;
import io.github.swagger2markup.utils.URIUtils;
import io.swagger.models.Swagger;
import io.swagger.parser.SwaggerParser;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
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
import java.nio.file.StandardOpenOption;

/**
 * @author Robert Winkler
 */
public class Swagger2MarkupConverter extends AbstractSchema2MarkupConverter<Swagger> {

    private final OverviewDocument overviewDocument;

    private final PathsDocument pathsDocument;

    private final DefinitionsDocument definitionsDocument;

    private final SecurityDocument securityDocument;

    private final SwaggerContext swaggerContext;

    public Swagger2MarkupConverter(SwaggerContext swaggerContext) {
        super(swaggerContext);
        this.swaggerContext = swaggerContext;
        this.overviewDocument = new OverviewDocument(swaggerContext);
        this.pathsDocument = new PathsDocument(swaggerContext);
        this.definitionsDocument = new DefinitionsDocument(swaggerContext);
        this.securityDocument = new SecurityDocument(swaggerContext);
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder from a URI.
     *
     * @param swaggerUri the URI
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(URI swaggerUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder using a remote URL.
     *
     * @param swaggerURL the remote URL
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(URL swaggerURL) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder using a local Path.
     *
     * @param swaggerPath the local Path
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(Path swaggerPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder from a given Swagger model.
     *
     * @param swagger the Swagger source.
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(Swagger swagger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder from a given Swagger YAML or JSON String.
     *
     * @param swaggerString the Swagger YAML or JSON String.
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(String swaggerString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Swagger2MarkupConverter.Builder from a given Swagger YAML or JSON reader.
     *
     * @param swaggerReader the Swagger YAML or JSON reader.
     * @return a Swagger2MarkupConverter
     */
    public static Builder from(Reader swaggerReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the global Context
     *
     * @return the global Context
     */
    public SwaggerContext getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the Swagger specification into the given {@code outputDirectory}.
     *
     * @param outputDirectory the output directory path
     */
    public void toFolder(Path outputDirectory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MarkupDocBuilder applyOverviewDocument() {
        return overviewDocument.apply(swaggerContext.createMarkupDocBuilder(), OverviewDocument.parameters(swaggerContext.getSchema()));
    }

    private MarkupDocBuilder applyPathsDocument() {
        return pathsDocument.apply(swaggerContext.createMarkupDocBuilder(), PathsDocument.parameters(swaggerContext.getSchema().getPaths()));
    }

    private MarkupDocBuilder applyDefinitionsDocument() {
        return definitionsDocument.apply(swaggerContext.createMarkupDocBuilder(), DefinitionsDocument.parameters(swaggerContext.getSchema().getDefinitions()));
    }

    private MarkupDocBuilder applySecurityDocument() {
        return securityDocument.apply(swaggerContext.createMarkupDocBuilder(), SecurityDocument.parameters(swaggerContext.getSchema().getSecurityDefinitions()));
    }

    /**
     * Converts the Swagger specification into the {@code outputPath} which can be either a directory (e.g /tmp) or a file without extension (e.g /tmp/swagger).
     * Internally the method invokes either {@code toFolder} or {@code toFile}. If the {@code outputPath} is a directory, the directory must exist.
     * Otherwise it cannot be determined if the {@code outputPath} is a directory or not.
     *
     * @param outputPath the output path
     */
    public void toPath(Path outputPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the Swagger specification the given {@code outputFile}.<br>
     * An extension identifying the markup language will be automatically added to file name.
     *
     * @param outputFile the output file
     */
    public void toFile(Path outputFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the Swagger specification the given {@code outputFile}.
     *
     * @param outputFile the output file
     */
    public void toFileWithoutExtension(Path outputFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds the document returns it as a String.
     *
     * @return the document as a String
     */
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final Swagger swagger;

        private final URI swaggerLocation;

        private Swagger2MarkupConfig config;

        private Swagger2MarkupExtensionRegistry extensionRegistry;

        /**
         * Creates a Builder from a remote URL.
         *
         * @param swaggerUrl the remote URL
         */
        Builder(URL swaggerUrl) {
            try {
                this.swaggerLocation = swaggerUrl.toURI();
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException("swaggerURL is in a wrong format", e);
            }
            this.swagger = readSwagger(swaggerUrl.toString());
        }

        /**
         * Creates a Builder from a local Path.
         *
         * @param swaggerPath the local Path
         */
        Builder(Path swaggerPath) {
            this.swaggerLocation = swaggerPath.toAbsolutePath().toUri();
            this.swagger = readSwagger(swaggerPath.toString());
        }

        /**
         * Creates a Builder using a given Swagger model.
         *
         * @param swagger the Swagger source.
         */
        Builder(Swagger swagger) {
            this.swagger = swagger;
            this.swaggerLocation = null;
        }

        /**
         * Uses the SwaggerParser to read the Swagger source.
         *
         * @param swaggerLocation the location of the Swagger source
         * @return the Swagger model
         */
        private Swagger readSwagger(String swaggerLocation) {
            Swagger swagger = new SwaggerParser().read(swaggerLocation);
            if (swagger == null) {
                throw new IllegalArgumentException("Failed to read the Swagger source");
            }
            return swagger;
        }

        public Builder withConfig(Swagger2MarkupConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExtensionRegistry(Swagger2MarkupExtensionRegistry registry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Swagger2MarkupConverter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void initExtensions(SwaggerContext context) {
            extensionRegistry.getSwaggerModelExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getOverviewDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getDefinitionsDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getPathsDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
            extensionRegistry.getSecurityDocumentExtensions().forEach(extension -> extension.setGlobalContext(context));
        }

        private void applySwaggerExtensions(SwaggerContext context) {
            extensionRegistry.getSwaggerModelExtensions().forEach(extension -> extension.apply(context.getSchema()));
        }
    }

    public static class SwaggerContext extends Context<Swagger> {

        private Swagger2MarkupConfig config;

        private Swagger2MarkupExtensionRegistry extensionRegistry;

        public SwaggerContext(Swagger2MarkupConfig config, Swagger2MarkupExtensionRegistry extensionRegistry, Swagger schema, URI swaggerLocation, Labels labels) {
            super(config, extensionRegistry, schema, swaggerLocation, labels);
            this.config = config;
            this.extensionRegistry = extensionRegistry;
        }

        @Override
        public Swagger2MarkupConfig getConfig() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Swagger2MarkupExtensionRegistry getExtensionRegistry() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MarkupDocBuilder createMarkupDocBuilder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
