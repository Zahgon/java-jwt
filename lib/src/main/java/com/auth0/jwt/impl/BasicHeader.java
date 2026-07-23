package com.auth0.jwt.impl;

import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.Header;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import static com.auth0.jwt.impl.JsonNodeClaim.extractClaim;

/**
 * The BasicHeader class implements the Header interface.
 */
class BasicHeader implements Header, Serializable {

    private static final long serialVersionUID = -4659137688548605095L;

    private final String algorithm;

    private final String type;

    private final String contentType;

    private final String keyId;

    private final Map<String, JsonNode> tree;

    private final ObjectCodec objectCodec;

    BasicHeader(String algorithm, String type, String contentType, String keyId, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
        this.algorithm = algorithm;
        this.type = type;
        this.contentType = contentType;
        this.keyId = keyId;
        this.tree = tree == null ? Collections.emptyMap() : Collections.unmodifiableMap(tree);
        this.objectCodec = objectCodec;
    }

    Map<String, JsonNode> getTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getKeyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Claim getHeaderClaim(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
