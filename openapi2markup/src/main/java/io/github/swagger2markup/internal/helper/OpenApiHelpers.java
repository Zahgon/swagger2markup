package io.github.swagger2markup.internal.helper;

import io.github.swagger2markup.adoc.ast.impl.DocumentImpl;
import io.github.swagger2markup.adoc.ast.impl.ParagraphBlockImpl;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Schema;
import org.apache.commons.lang3.StringUtils;
import org.asciidoctor.ast.Block;
import org.asciidoctor.ast.Document;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.ast.Table;
import java.util.List;
import static io.github.swagger2markup.adoc.converter.internal.Delimiters.LINE_SEPARATOR;

public class OpenApiHelpers {

    public static void appendDescription(StructuralNode node, String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Document generateInnerDoc(Table table, String documentContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Document generateInnerDoc(Table table, String documentContent, String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String requiredIndicator(boolean isRequired, String labelRequired, String labelOptional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String superScript(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String subScript(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String italicUnconstrained(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String boldUnconstrained(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String monospaced(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSchemaTypeAsString(Schema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getSchemaType(Schema<?> schema) {
        String type = schema.getType();
        if (StringUtils.isNotEmpty(type)) {
            return type;
        } else {
            return generateRefLink(schema.get$ref());
        }
    }

    private static String generateRefLink(String ref) {
        if (StringUtils.isNotBlank(ref)) {
            String anchor = ref.toLowerCase().replaceFirst("#", "").replaceAll("/", "_");
            return "<<" + anchor + ">>" + LINE_SEPARATOR;
        }
        return "";
    }
}
