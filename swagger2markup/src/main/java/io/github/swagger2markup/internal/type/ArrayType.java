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
package io.github.swagger2markup.internal.type;

import io.github.swagger2markup.markup.builder.MarkupDocBuilder;
import static org.apache.commons.lang3.StringUtils.isNotBlank;

/**
 * Array type abstraction
 */
public class ArrayType extends Type {

    private String collectionFormat;

    private Type ofType;

    public ArrayType(String name, Type ofType) {
        this(name, ofType, null);
    }

    public ArrayType(String name, Type ofType, String collectionFormat) {
        super(name);
        this.collectionFormat = collectionFormat;
        this.ofType = ofType;
    }

    @Override
    public String displaySchema(MarkupDocBuilder docBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCollectionFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCollectionFormat(String collectionFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getOfType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOfType(Type ofType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
