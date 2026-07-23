package com.auth0.jwt.impl;

import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.Payload;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.Serializable;
import java.time.Instant;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static com.auth0.jwt.impl.JsonNodeClaim.extractClaim;

/**
 * Decoder of string JSON Web Tokens into their POJO representations.
 * <p>
 * This class is thread-safe.
 *
 * @see Payload
 */
class PayloadImpl implements Payload, Serializable {

    private static final long serialVersionUID = 1659021498824562311L;

    private final String issuer;

    private final String subject;

    private final List<String> audience;

    private final Instant expiresAt;

    private final Instant notBefore;

    private final Instant issuedAt;

    private final String jwtId;

    private final Map<String, JsonNode> tree;

    private final ObjectCodec objectCodec;

    PayloadImpl(String issuer, String subject, List<String> audience, Instant expiresAt, Instant notBefore, Instant issuedAt, String jwtId, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
        this.issuer = issuer;
        this.subject = subject;
        this.audience = audience != null ? Collections.unmodifiableList(audience) : null;
        this.expiresAt = expiresAt;
        this.notBefore = notBefore;
        this.issuedAt = issuedAt;
        this.jwtId = jwtId;
        this.tree = tree != null ? Collections.unmodifiableMap(tree) : Collections.emptyMap();
        this.objectCodec = objectCodec;
    }

    Map<String, JsonNode> getTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIssuer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSubject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getAudience() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getExpiresAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getExpiresAtAsInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getIssuedAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getIssuedAtAsInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date getNotBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getNotBeforeAsInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Claim getClaim(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Claim> getClaims() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
