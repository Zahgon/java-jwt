package com.auth0.jwt;

import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.impl.JWTParser;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Header;
import com.auth0.jwt.interfaces.Payload;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * The JWTDecoder class holds the decode method to parse a given JWT token into it's JWT representation.
 * <p>
 * This class is thread-safe.
 */
@SuppressWarnings("WeakerAccess")
final class JWTDecoder implements DecodedJWT, Serializable {

    private static final long serialVersionUID = 1873362438023312895L;

    private final String[] parts;

    private final Header header;

    private final Payload payload;

    JWTDecoder(String jwt) throws JWTDecodeException {
        this(new JWTParser(), jwt);
    }

    JWTDecoder(JWTParser converter, String jwt) throws JWTDecodeException {
        parts = TokenUtils.splitToken(jwt);
        String headerJson;
        String payloadJson;
        try {
            headerJson = new String(Base64.getUrlDecoder().decode(parts[0]), StandardCharsets.UTF_8);
            payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        } catch (NullPointerException e) {
            throw new JWTDecodeException("The UTF-8 Charset isn't initialized.", e);
        } catch (IllegalArgumentException e) {
            throw new JWTDecodeException("The input is not a valid base 64 encoded string.", e);
        }
        header = converter.parseHeader(headerJson);
        payload = converter.parsePayload(payloadJson);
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
    public Date getNotBefore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getNotBeforeAsInstant() {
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

    @Override
    public String getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
