package com.auth0.jwt;

import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.SignatureGenerationException;
import com.auth0.jwt.impl.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;
import java.util.Map.Entry;

/**
 * The JWTCreator class holds the sign method to generate a complete JWT (with Signature)
 * from a given Header and Payload content.
 * <p>
 * This class is thread-safe.
 */
@SuppressWarnings("WeakerAccess")
public final class JWTCreator {

    private final Algorithm algorithm;

    private final String headerJson;

    private final String payloadJson;

    private static final ObjectMapper mapper;

    private static final SimpleModule module;

    static {
        module = new SimpleModule();
        module.addSerializer(PayloadClaimsHolder.class, new PayloadSerializer());
        module.addSerializer(HeaderClaimsHolder.class, new HeaderSerializer());
        mapper = JsonMapper.builder().configure(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY, true).build().registerModule(module);
    }

    private JWTCreator(Algorithm algorithm, Map<String, Object> headerClaims, Map<String, Object> payloadClaims) throws JWTCreationException {
        this.algorithm = algorithm;
        try {
            headerJson = mapper.writeValueAsString(new HeaderClaimsHolder(headerClaims));
            payloadJson = mapper.writeValueAsString(new PayloadClaimsHolder(payloadClaims));
        } catch (JsonProcessingException e) {
            throw new JWTCreationException("Some of the Claims couldn't be converted to a valid JSON format.", e);
        }
    }

    static JWTCreator.Builder init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder class holds the Claims that defines the JWT to be created.
     */
    public static class Builder {

        private final Map<String, Object> payloadClaims;

        private final Map<String, Object> headerClaims;

        Builder() {
            this.payloadClaims = new LinkedHashMap<>();
            this.headerClaims = new LinkedHashMap<>();
        }

        public Builder withHeader(Map<String, Object> headerClaims) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withHeader(String headerClaimsJson) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withKeyId(String keyId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIssuer(String issuer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withSubject(String subject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withAudience(String... audience) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExpiresAt(Date expiresAt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExpiresAt(Instant expiresAt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withNotBefore(Date notBefore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withNotBefore(Instant notBefore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIssuedAt(Date issuedAt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIssuedAt(Instant issuedAt) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJWTId(String jwtId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Boolean value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Integer value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Long value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Double value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, String value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Date value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Instant value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, Map<String, ?> map) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClaim(String name, List<?> list) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withNullClaim(String name) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withArrayClaim(String name, String[] items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withArrayClaim(String name, Integer[] items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withArrayClaim(String name, Long[] items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withPayload(Map<String, ?> payloadClaims) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withPayload(String payloadClaimsJson) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean validatePayload(Map<String, ?> payload) {
            for (Map.Entry<String, ?> entry : payload.entrySet()) {
                String key = entry.getKey();
                assertNonNull(key);
                Object value = entry.getValue();
                if (value instanceof List && !validateClaim((List<?>) value)) {
                    return false;
                } else if (value instanceof Map && !validateClaim((Map<?, ?>) value)) {
                    return false;
                } else if (!isSupportedType(value)) {
                    return false;
                }
            }
            return true;
        }

        private static boolean validateClaim(Map<?, ?> map) {
            // do not accept null values in maps
            for (Entry<?, ?> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (!isSupportedType(value)) {
                    return false;
                }
                if (!(entry.getKey() instanceof String)) {
                    return false;
                }
            }
            return true;
        }

        private static boolean validateClaim(List<?> list) {
            // accept null values in list
            for (Object object : list) {
                if (!isSupportedType(object)) {
                    return false;
                }
            }
            return true;
        }

        private static boolean isSupportedType(Object value) {
            if (value instanceof List) {
                return validateClaim((List<?>) value);
            } else if (value instanceof Map) {
                return validateClaim((Map<?, ?>) value);
            } else {
                return isBasicType(value);
            }
        }

        private static boolean isBasicType(Object value) {
            if (value == null) {
                return true;
            } else {
                Class<?> c = value.getClass();
                if (c.isArray()) {
                    return c == Integer[].class || c == Long[].class || c == String[].class;
                }
                return c == String.class || c == Integer.class || c == Long.class || c == Double.class || c == Date.class || c == Instant.class || c == Boolean.class;
            }
        }

        public String sign(Algorithm algorithm) throws IllegalArgumentException, JWTCreationException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void assertNonNull(String name) {
            if (name == null) {
                throw new IllegalArgumentException("The Custom Claim's name can't be null.");
            }
        }

        private void addClaim(String name, Object value) {
            payloadClaims.put(name, value);
        }
    }

    private String sign() throws SignatureGenerationException {
        String header = Base64.getUrlEncoder().withoutPadding().encodeToString(headerJson.getBytes(StandardCharsets.UTF_8));
        String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
        byte[] signatureBytes = algorithm.sign(header.getBytes(StandardCharsets.UTF_8), payload.getBytes(StandardCharsets.UTF_8));
        String signature = Base64.getUrlEncoder().withoutPadding().encodeToString((signatureBytes));
        return String.format("%s.%s.%s", header, payload, signature);
    }
}
