/*
 * Copyright 2017 Robert Winkler
 * Modified December 12 2016 by Cas Eliëns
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
package io.github.swagger2markup.config.builder;

import com.google.common.collect.Ordering;
import io.github.swagger2markup.*;
import io.github.swagger2markup.config.*;
import io.github.swagger2markup.model.Parameter;
import io.github.swagger2markup.model.PathOperation;
import org.apache.commons.configuration2.AbstractConfiguration;
import org.apache.commons.configuration2.CompositeConfiguration;
import org.apache.commons.configuration2.Configuration;
import org.apache.commons.configuration2.SystemConfiguration;
import org.apache.commons.configuration2.builder.fluent.Configurations;
import org.apache.commons.configuration2.convert.DefaultListDelimiterHandler;
import org.apache.commons.configuration2.ex.ConfigurationException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import static io.github.swagger2markup.Schema2MarkupProperties.*;

public abstract class Schema2MarkupConfigBuilder<T extends Schema2MarkupConfigBuilder, C extends Schema2MarkupConfigBuilder.DefaultSchema2MarkupConfig> {

    public static final Ordering<PathOperation> OPERATION_METHOD_NATURAL_ORDERING = Ordering.explicit("POST", "GET", "PUT", "DELETE", "PATCH", "HEAD", "OPTIONS").onResultOf(PathOperation::getHttpMethod);

    public static final Ordering<PathOperation> OPERATION_PATH_NATURAL_ORDERING = Ordering.natural().onResultOf(PathOperation::getPath);

    public static final Ordering<Parameter> PARAMETER_IN_NATURAL_ORDERING = Ordering.explicit("header", "path", "query", "formData", "body").onResultOf(Parameter::getIn);

    public static final Ordering<Parameter> PARAMETER_NAME_NATURAL_ORDERING = Ordering.natural().onResultOf(Parameter::getName);

    static final String PROPERTIES_DEFAULT = "io/github/swagger2markup/config/default.properties";

    protected C config;

    //reference to self as the subclass type
    private final T self;

    public Schema2MarkupConfigBuilder(final Class<T> selfClass, C config, Schema2MarkupProperties schema2MarkupProperties, Configuration configuration) {
        this.self = selfClass.cast(this);
        this.config = config;
        config.listDelimiterEnabled = schema2MarkupProperties.getBoolean(LIST_DELIMITER_ENABLED, false);
        config.listDelimiter = schema2MarkupProperties.getString(LIST_DELIMITER, ",").charAt(0);
        if (config.listDelimiterEnabled && configuration instanceof AbstractConfiguration) {
            ((AbstractConfiguration) configuration).setListDelimiterHandler(new DefaultListDelimiterHandler(config.listDelimiter));
        }
        config.requestExamplesFormat = schema2MarkupProperties.getRequiredString(REQUEST_EXAMPLES_FORMAT);
        config.requestExamplesSourceFormat = schema2MarkupProperties.getRequiredString(REQUEST_EXAMPLES_SOURCE_FORMAT);
        config.requestExamplesHost = schema2MarkupProperties.getRequiredString(REQUEST_EXAMPLES_HOST);
        config.requestExamplesSchema = schema2MarkupProperties.getRequiredString(REQUEST_EXAMPLES_SCHEMA);
        config.requestExamplesHideBasePath = schema2MarkupProperties.getRequiredBoolean(REQUEST_EXAMPLES_HIDE_BASE_PATH);
        config.requestExamplesQueryArrayStyle = schema2MarkupProperties.getRequiredString(REQUEST_EXAMPLES_QUERY_ARRAY_STYLE);
        config.requestExamplesIncludeAllQueryParams = schema2MarkupProperties.getRequiredBoolean(REQUEST_EXAMPLES_INCLUDE_ALL_QUERY_PARAMS);
        config.markupLanguage = schema2MarkupProperties.getRequiredMarkupLanguage(MARKUP_LANGUAGE);
        config.schemaMarkupLanguage = schema2MarkupProperties.getRequiredMarkupLanguage(SWAGGER_MARKUP_LANGUAGE);
        config.generatedExamplesEnabled = schema2MarkupProperties.getRequiredBoolean(GENERATED_EXAMPLES_ENABLED);
        config.hostnameEnabled = schema2MarkupProperties.getRequiredBoolean(HOSTNAME_ENABLED);
        config.basePathPrefixEnabled = schema2MarkupProperties.getRequiredBoolean(BASE_PATH_PREFIX_ENABLED);
        config.separatedDefinitionsEnabled = schema2MarkupProperties.getRequiredBoolean(SEPARATED_DEFINITIONS_ENABLED);
        config.separatedOperationsEnabled = schema2MarkupProperties.getRequiredBoolean(SEPARATED_OPERATIONS_ENABLED);
        config.pathsGroupedBy = schema2MarkupProperties.getGroupBy(PATHS_GROUPED_BY);
        config.language = schema2MarkupProperties.getLanguage(OUTPUT_LANGUAGE);
        config.inlineSchemaEnabled = schema2MarkupProperties.getRequiredBoolean(INLINE_SCHEMA_ENABLED);
        config.interDocumentCrossReferencesEnabled = schema2MarkupProperties.getRequiredBoolean(INTER_DOCUMENT_CROSS_REFERENCES_ENABLED);
        config.interDocumentCrossReferencesPrefix = schema2MarkupProperties.getString(INTER_DOCUMENT_CROSS_REFERENCES_PREFIX, null);
        config.flatBodyEnabled = schema2MarkupProperties.getRequiredBoolean(FLAT_BODY_ENABLED);
        config.pathSecuritySectionEnabled = schema2MarkupProperties.getRequiredBoolean(PATH_SECURITY_SECTION_ENABLED);
        config.anchorPrefix = schema2MarkupProperties.getString(ANCHOR_PREFIX, null);
        config.overviewDocument = schema2MarkupProperties.getRequiredString(OVERVIEW_DOCUMENT);
        config.pathsDocument = schema2MarkupProperties.getRequiredString(PATHS_DOCUMENT);
        config.definitionsDocument = schema2MarkupProperties.getRequiredString(DEFINITIONS_DOCUMENT);
        config.securityDocument = schema2MarkupProperties.getRequiredString(SECURITY_DOCUMENT);
        config.separatedOperationsFolder = schema2MarkupProperties.getRequiredString(SEPARATED_OPERATIONS_FOLDER);
        config.separatedDefinitionsFolder = schema2MarkupProperties.getRequiredString(SEPARATED_DEFINITIONS_FOLDER);
        config.tagOrderBy = schema2MarkupProperties.getOrderBy(TAG_ORDER_BY);
        config.operationOrderBy = schema2MarkupProperties.getOrderBy(OPERATION_ORDER_BY);
        config.definitionOrderBy = schema2MarkupProperties.getOrderBy(DEFINITION_ORDER_BY);
        config.parameterOrderBy = schema2MarkupProperties.getOrderBy(PARAMETER_ORDER_BY);
        config.propertyOrderBy = schema2MarkupProperties.getOrderBy(PROPERTY_ORDER_BY);
        config.responseOrderBy = schema2MarkupProperties.getOrderBy(RESPONSE_ORDER_BY);
        Optional<String> lineSeparator = schema2MarkupProperties.getString(LINE_SEPARATOR);
        if (lineSeparator.isPresent() && StringUtils.isNoneBlank(lineSeparator.get())) {
            config.lineSeparator = LineSeparator.valueOf(lineSeparator.get());
        }
        config.pageBreakLocations = schema2MarkupProperties.getPageBreakLocations(PAGE_BREAK_LOCATIONS);
        Optional<Pattern> headerPattern = schema2MarkupProperties.getHeaderPattern(HEADER_REGEX);
        config.headerPattern = headerPattern.orElse(null);
        Configuration swagger2markupConfiguration = schema2MarkupProperties.getConfiguration().subset(PROPERTIES_PREFIX);
        Configuration extensionsConfiguration = swagger2markupConfiguration.subset(EXTENSION_PREFIX);
        config.extensionsProperties = new Schema2MarkupProperties(extensionsConfiguration);
        config.asciidocPegdownTimeoutMillis = schema2MarkupProperties.getRequiredInt(ASCIIDOC_PEGDOWN_TIMEOUT);
    }

    /**
     * Loads the default properties from the classpath.
     *
     * @return the default properties
     */
    public static Configuration getDefaultConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void buildNaturalOrdering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds the OpenApi2MarkupConfig.
     *
     * @return the OpenApi2MarkupConfig
     */
    public abstract C build();

    /**
     * Specifies the markup language which should be used to generate the files.
     *
     * @param markupLanguage the markup language which is used to generate the files
     * @return this builder
     */
    public T withMarkupLanguage(MarkupLanguage markupLanguage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies the markup language used in Swagger descriptions.
     *
     * @param markupLanguage the markup language used in Swagger descriptions
     * @return this builder
     */
    public T withSwaggerMarkupLanguage(MarkupLanguage markupLanguage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Include generated examples into the documents.
     *
     * @return this builder
     */
    public T withGeneratedExamples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * In addition to the Definitions file, also create separate definition files for each model definition.
     *
     * @return this builder
     */
    public T withSeparatedDefinitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * In addition to the Paths file, also create separate operation files for each operation.
     *
     * @return this builder
     */
    public T withSeparatedOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allows properties to contain a list of elements delimited by a specified character.
     *
     * @return this builder
     */
    public T withListDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies the list delimiter which should be used.
     *
     * @param delimiter the delimiter
     * @return this builder
     */
    public T withListDelimiter(Character delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies if the paths should be grouped by tags or stay as-is.
     *
     * @param pathsGroupedBy the GroupBy enum
     * @return this builder
     */
    public T withPathsGroupedBy(GroupBy pathsGroupedBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies the regex pattern to use for grouping paths.
     *
     * @param headerRegex regex pattern string containing one capture group
     * @return this builder
     * @throws PatternSyntaxException when pattern cannot be compiled
     */
    public T withHeaderRegex(String headerRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies labels language of output files.
     *
     * @param language the enum
     * @return this builder
     */
    public T withOutputLanguage(Language language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Disable inline schema support.
     *
     * @return this builder
     */
    public T withoutInlineSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies tag ordering.<br>
     * By default tag ordering == {@link OrderBy#NATURAL}.<br>
     * Use {@link #withTagOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy tag ordering
     * @return this builder
     */
    public T withTagOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order tags.
     *
     * @param tagOrdering tag ordering
     * @return this builder
     */
    public T withTagOrdering(Comparator<String> tagOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies operation ordering.<br>
     * By default operation ordering == {@link OrderBy#AS_IS}.<br>
     * Use {@link #withOperationOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy operation ordering
     * @return this builder
     */
    public T withOperationOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order operations.
     *
     * @param operationOrdering operation ordering
     * @return this builder
     */
    public T withOperationOrdering(Comparator<PathOperation> operationOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies definition ordering.<br>
     * By default definition ordering == {@link OrderBy#NATURAL}.<br>
     * Use {@link #withDefinitionOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy definition ordering
     * @return this builder
     */
    public T withDefinitionOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order definitions.
     *
     * @param definitionOrdering definition ordering
     * @return this builder
     */
    public T withDefinitionOrdering(Comparator<String> definitionOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies parameter ordering.<br>
     * By default parameter ordering == {@link OrderBy#NATURAL}.<br>
     * Use {@link #withParameterOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy parameter ordering
     * @return this builder
     */
    public T withParameterOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order parameters.
     *
     * @param parameterOrdering parameter ordering
     * @return this builder
     */
    public T withParameterOrdering(Comparator<Parameter> parameterOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies property ordering.<br>
     * By default property ordering == {@link OrderBy#NATURAL}.<br>
     * Use {@link #withPropertyOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy property ordering
     * @return this builder
     */
    public T withPropertyOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order properties.
     *
     * @param propertyOrdering property ordering
     * @return this builder
     */
    public T withPropertyOrdering(Comparator<String> propertyOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies response ordering.<br>
     * By default response ordering == {@link OrderBy#NATURAL}.<br>
     * Use {@link #withResponseOrdering(Comparator)} to set a custom ordering.
     *
     * @param orderBy response ordering
     * @return this builder
     */
    public T withResponseOrdering(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies a custom comparator function to order responses.
     *
     * @param responseOrdering response ordering
     * @return this builder
     */
    public T withResponseOrdering(Comparator<String> responseOrdering) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable use of inter-document cross-references when needed.
     *
     * @param prefix Prefix to document in all inter-document cross-references.
     * @return this builder
     */
    public T withInterDocumentCrossReferences(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable use of inter-document cross-references when needed.
     *
     * @return this builder
     */
    public T withInterDocumentCrossReferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Optionally isolate the body parameter, if any, from other parameters.
     *
     * @return this builder
     */
    public T withFlatBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Optionally disable the security section for path sections
     *
     * @return this builder
     */
    public T withoutPathSecuritySection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prepend the base path to all paths.
     *
     * @return this builder
     */
    public T withBasePathPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Optionally prefix all anchors for uniqueness.
     *
     * @param anchorPrefix anchor prefix.
     * @return this builder
     */
    public T withAnchorPrefix(String anchorPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the page break locations
     *
     * @param locations List of locations to create new pages
     * @return this builder
     */
    public T withPageBreaks(List<PageBreakLocations> locations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies the line separator which should be used.
     *
     * @param lineSeparator the lineSeparator
     * @return this builder
     */
    public T withLineSeparator(LineSeparator lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies the request examples format to use.
     *
     * @param requestExamplesFormat `basic`, `curl` or `invoke-webrequest`
     * @return this builder
     */
    public T withRequestExamplesFormat(String requestExamplesFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * format name which should be used to highlight source block with request example string
     *
     * @param requestExamplesSourceFormat any string or `default`
     * @return this builder
     */
    public T withRequestExamplesSourceFormat(String requestExamplesSourceFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should we hide, inherit or override hostname (e.g. with google.com) from  yml file
     *
     * @param requestExamplesHost  `hide`, `inherit` or string with hostname to be used in request example
     * @return this builder
     */
    public T withRequestExamplesHost(String requestExamplesHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should we hide, inherit or override schema (http, https name it) from yml file
     *
     * @param requestExamplesSchema `hide`, `inherit` or string with schema name to be used in request example
     * @return this builder
     */
    public T withRequestExamplesSchema(String requestExamplesSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should we hide or show base path in example request endpoint address
     *
     * @param requestExamplesHideBasePath true or false
     * @return this builder
     * @throws PatternSyntaxException when pattern cannot be compiled
     */
    public T withRequestExamplesHideBasePath(boolean requestExamplesHideBasePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should we output optional query params in source block with request example string
     *
     * @param requestExamplesIncludeAllQueryParams false if example request should contain only required params
     * @return this builder
     */
    public T withRequestExamplesIncludeAllQueryParams(boolean requestExamplesIncludeAllQueryParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * How we should output array query params
     *
     * @param requestExamplesQueryArrayStyle `single` —  single time (similar to basic types), `commaSeparated` — single time with multiple comma
     *      separated values, `multiple` times with same param name and different values, `multiple[]` times with array
     *      brackets as param name suffix.
     * @return this builder
     */
    public T withRequestExamplesQueryArrayStyle(String requestExamplesQueryArrayStyle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static CompositeConfiguration getCompositeConfiguration(Configuration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default implementation of {@link Schema2MarkupConfig}
     */
    public static class DefaultSchema2MarkupConfig implements Schema2MarkupConfig {

        MarkupLanguage markupLanguage;

        MarkupLanguage schemaMarkupLanguage;

        boolean generatedExamplesEnabled;

        String requestExamplesFormat;

        String requestExamplesSourceFormat;

        String requestExamplesHost;

        String requestExamplesSchema;

        boolean requestExamplesHideBasePath;

        boolean requestExamplesIncludeAllQueryParams;

        String requestExamplesQueryArrayStyle;

        boolean hostnameEnabled;

        boolean basePathPrefixEnabled;

        boolean separatedDefinitionsEnabled;

        boolean separatedOperationsEnabled;

        GroupBy pathsGroupedBy;

        Language language;

        boolean inlineSchemaEnabled;

        OrderBy tagOrderBy;

        Comparator<String> tagOrdering;

        OrderBy operationOrderBy;

        Comparator<PathOperation> operationOrdering;

        OrderBy definitionOrderBy;

        Comparator<String> definitionOrdering;

        OrderBy parameterOrderBy;

        Comparator<Parameter> parameterOrdering;

        OrderBy propertyOrderBy;

        Comparator<String> propertyOrdering;

        OrderBy responseOrderBy;

        Comparator<String> responseOrdering;

        boolean interDocumentCrossReferencesEnabled;

        String interDocumentCrossReferencesPrefix;

        boolean flatBodyEnabled;

        boolean pathSecuritySectionEnabled;

        String anchorPrefix;

        LineSeparator lineSeparator;

        String overviewDocument;

        String pathsDocument;

        String definitionsDocument;

        String securityDocument;

        String separatedOperationsFolder;

        String separatedDefinitionsFolder;

        Character listDelimiter;

        boolean listDelimiterEnabled;

        int asciidocPegdownTimeoutMillis;

        List<PageBreakLocations> pageBreakLocations;

        Pattern headerPattern;

        Schema2MarkupProperties extensionsProperties;

        @Override
        public MarkupLanguage getMarkupLanguage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MarkupLanguage getSchemaMarkupLanguage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isGeneratedExamplesEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSeparatedDefinitionsEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isSeparatedOperationsEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public GroupBy getPathsGroupedBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Language getLanguage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isInlineSchemaEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getTagOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Pattern getHeaderPattern() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<String> getTagOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getOperationOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<PathOperation> getOperationOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getDefinitionOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<String> getDefinitionOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getParameterOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<Parameter> getParameterOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getPropertyOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<String> getPropertyOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public OrderBy getResponseOrderBy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Comparator<String> getResponseOrdering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isInterDocumentCrossReferencesEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getInterDocumentCrossReferencesPrefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isFlatBodyEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPathSecuritySectionEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getAnchorPrefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getOverviewDocument() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getPathsDocument() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getDefinitionsDocument() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getSecurityDocument() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getSeparatedOperationsFolder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getSeparatedDefinitionsFolder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public LineSeparator getLineSeparator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Character getListDelimiter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isListDelimiterEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Schema2MarkupProperties getExtensionsProperties() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isHostnameEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isBasePathPrefixEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<PageBreakLocations> getPageBreakLocations() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getAsciidocPegdownTimeoutMillis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getRequestExamplesFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getRequestExamplesSourceFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean getRequestExamplesIncludeAllQueryParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getRequestExamplesQueryArrayStyle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getRequestExamplesHost() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getRequestExamplesSchema() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean getRequestExamplesHideBasePath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
