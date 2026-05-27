package io.github.swagger2markup.adoc.ast.impl;

import org.asciidoctor.ast.ContentNode;
import org.asciidoctor.ast.Document;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("SuspiciousMethodCalls")
public abstract class ContentNodeImpl implements ContentNode {

    private String id;

    private final String context;

    private final Map<String, Object> attributes;

    private final List<String> roles;

    private final ContentNode parent;

    public ContentNodeImpl(ContentNode parent, String context) {
        this(parent, context, new HashMap<>(), new ArrayList<>());
    }

    public ContentNodeImpl(ContentNode parent, String context, Map<String, Object> attributes, List<String> roles) {
        this.parent = parent;
        this.context = context;
        this.attributes = attributes;
        this.roles = roles;
    }

    @Override
    @Deprecated
    public String id() {
        return getId();
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public String context() {
        return getContext();
    }

    @Override
    public String getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public ContentNode parent() {
        return getParent();
    }

    @Override
    public ContentNode getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public Document document() {
        return getDocument();
    }

    @Override
    public Document getDocument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNodeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public Object getAttr(Object name, Object defaultValue, boolean inherit) {
        return getAttribute(name, defaultValue, inherit);
    }

    @Override
    @Deprecated
    public Object getAttr(Object name, Object defaultValue) {
        return getAttribute(name, defaultValue);
    }

    @Override
    @Deprecated
    public Object getAttr(Object name) {
        return getAttribute(name);
    }

    @Override
    public Object getAttribute(Object name, Object defaultValue, boolean inherit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(Object name, Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public boolean isAttr(Object name, Object expected, boolean inherit) {
        return isAttribute(name, expected, inherit);
    }

    @Override
    @Deprecated
    public boolean isAttr(Object name, Object expected) {
        return isAttribute(name, expected);
    }

    @Override
    public boolean isAttribute(Object name, Object expected, boolean inherit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAttribute(Object name, Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public boolean hasAttr(Object name) {
        return hasAttribute(name);
    }

    @Override
    @Deprecated
    public boolean hasAttr(Object name, boolean inherited) {
        return hasAttribute(name, inherited);
    }

    @Override
    public boolean hasAttribute(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasAttribute(Object name, boolean inherited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public boolean setAttr(Object name, Object value, boolean overwrite) {
        return setAttribute(name, value, overwrite);
    }

    @Override
    public boolean setAttribute(Object name, Object value, boolean overwrite) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean setAttribute(String name, Object value, boolean overwrite) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object removeAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeAttribute(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOption(Object name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean setOption(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object removeOption(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public String role() {
        return getRole();
    }

    @Override
    public List<String> getRoles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeRole(String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReftext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getReftext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String iconUri(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String mediaUri(String target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String imageUri(String targetImage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String imageUri(String targetImage, String assetDirKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readAsset(String path, Map<Object, Object> opts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String normalizeWebPath(String path, String start, boolean preserveUriTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
