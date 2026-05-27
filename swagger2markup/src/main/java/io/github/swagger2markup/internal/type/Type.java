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

/**
 * Type abstraction for display purpose
 */
public abstract class Type {

    protected String name;

    private String uniqueName;

    public Type(String name, String uniqueName) {
        this.name = name;
        this.uniqueName = uniqueName;
    }

    public Type(String name) {
        this(name, name);
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUniqueName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUniqueName(String uniqueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract String displaySchema(MarkupDocBuilder docBuilder);
}
