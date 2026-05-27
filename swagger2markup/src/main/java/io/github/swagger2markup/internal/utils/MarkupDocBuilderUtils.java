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
package io.github.swagger2markup.internal.utils;

import io.github.swagger2markup.markup.builder.MarkupDocBuilder;
import io.github.swagger2markup.markup.builder.MarkupLanguage;
import org.apache.commons.lang3.StringUtils;
import java.io.StringReader;

public class MarkupDocBuilderUtils {

    public static MarkupDocBuilder copyMarkupDocBuilder(MarkupDocBuilder markupDocBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String literalText(MarkupDocBuilder markupDocBuilder, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String escapeText(String text) {
        if (text.startsWith("*")) {
            text = "\\" + text;
        }
        return text;
    }

    public static String boldText(MarkupDocBuilder markupDocBuilder, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String italicText(MarkupDocBuilder markupDocBuilder, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String crossReference(MarkupDocBuilder markupDocBuilder, String document, String anchor, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String markupDescription(MarkupLanguage swaggerMarkupLanguage, MarkupDocBuilder markupDocBuilder, String markupText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
