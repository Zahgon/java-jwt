package com.auth0.jwt.impl;

import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.Claim;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.lang.reflect.Array;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * The JsonNodeClaim retrieves a claim value from a JsonNode object.
 */
class JsonNodeClaim implements Claim {

    private final ObjectCodec codec;

    private final JsonNode data;

    private JsonNodeClaim(JsonNode node, ObjectCodec codec) {
        this.data = node;
        this.codec = codec;
    }

    @Override
    public Boolean asBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer asInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long asLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double asDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date asDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant asInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] asArray(Class<T> clazz) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> asList(Class<T> clazz) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> asMap() throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T as(Class<T> clazz) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Claim extractClaim(String claimName, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Claim claimFromNode(JsonNode node, ObjectCodec objectCodec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
