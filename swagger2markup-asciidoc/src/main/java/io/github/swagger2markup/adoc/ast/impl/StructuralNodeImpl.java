package io.github.swagger2markup.adoc.ast.impl;

import io.github.swagger2markup.adoc.AsciidocConverter;
import org.asciidoctor.ast.Cursor;
import org.asciidoctor.ast.StructuralNode;
import java.util.*;

public class StructuralNodeImpl extends ContentNodeImpl implements StructuralNode {

    private String title;

    private String caption;

    private String style;

    private final Object content;

    private final List<StructuralNode> blocks;

    private Integer level;

    private final String contentModel;

    private List<String> subs;

    private final AsciidocConverter converter = new AsciidocConverter(AsciidocConverter.NAME, new HashMap<>());

    public StructuralNodeImpl(StructuralNode parent, String context) {
        this(parent, context, new HashMap<>());
    }

    public StructuralNodeImpl(StructuralNode parent, String context, Map<String, Object> attributes) {
        this(parent, context, attributes, null);
    }

    public StructuralNodeImpl(StructuralNode parent, String context, Object content) {
        this(parent, context, new HashMap<>(), content);
    }

    public StructuralNodeImpl(StructuralNode parent, String context, Map<String, Object> attributes, Object content) {
        this(parent, context, attributes, new ArrayList<>(), content, new ArrayList<>(), "", new ArrayList<>());
    }

    public StructuralNodeImpl(StructuralNode parent, String context, Map<String, Object> attributes, List<String> roles, Object content, List<StructuralNode> blocks, String contentModel, List<String> subs) {
        this(parent, context, attributes, roles, content, blocks, calculateLevel(parent), contentModel, subs);
    }

    public StructuralNodeImpl(StructuralNode parent, String context, Map<String, Object> attributes, List<String> roles, Object content, List<StructuralNode> blocks, Integer level, String contentModel, List<String> subs) {
        super(parent, context, attributes, roles);
        this.content = content;
        this.blocks = blocks;
        this.level = level;
        this.contentModel = contentModel;
        this.subs = subs;
    }

    @Override
    @Deprecated
    public String title() {
        return getTitle();
    }

    @Override
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCaption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCaption(String caption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public String style() {
        return getStyle();
    }

    @Override
    public String getStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStyle(String style) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public List<StructuralNode> blocks() {
        return getBlocks();
    }

    @Override
    public List<StructuralNode> getBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void append(StructuralNode block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public Object content() {
        return getContent();
    }

    @Override
    public Object getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String convert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cursor getSourceLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContentModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getSubstitutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSubstitutionEnabled(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prependSubstitution(String substitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSubstitutions(String... substitutions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<StructuralNode> findBy(Map<Object, Object> selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Integer calculateLevel(StructuralNode parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
