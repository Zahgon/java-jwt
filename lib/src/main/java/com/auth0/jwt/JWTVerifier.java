package com.auth0.jwt;

import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.*;
import com.auth0.jwt.impl.JWTParser;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.impl.ExpectedCheckHolder;
import com.auth0.jwt.interfaces.Verification;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.BiPredicate;

/**
 * The JWTVerifier class holds the verify method to assert that a given Token has not only a proper JWT format,
 * but also its signature matches.
 * <p>
 * This class is thread-safe.
 *
 * @see com.auth0.jwt.interfaces.JWTVerifier
 */
public final class JWTVerifier implements com.auth0.jwt.interfaces.JWTVerifier {

    private final Algorithm algorithm;

    final List<ExpectedCheckHolder> expectedChecks;

    private final JWTParser parser;

    JWTVerifier(Algorithm algorithm, List<ExpectedCheckHolder> expectedChecks) {
        this.algorithm = algorithm;
        this.expectedChecks = Collections.unmodifiableList(expectedChecks);
        this.parser = new JWTParser();
    }

    static Verification init(Algorithm algorithm) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link Verification} implementation that accepts all the expected Claim values for verification, and
     * builds a {@link com.auth0.jwt.interfaces.JWTVerifier} used to verify a JWT's signature and expected claims.
     *
     * Note that this class is <strong>not</strong> thread-safe. Calling {@link #build()} returns an instance of
     * {@link com.auth0.jwt.interfaces.JWTVerifier} which can be reused.
     */
    public static class BaseVerification implements Verification {

        private final Algorithm algorithm;

        private final List<ExpectedCheckHolder> expectedChecks;

        private long defaultLeeway;

        private final Map<String, Long> customLeeways;

        private boolean ignoreIssuedAt;

        private Clock clock;

        BaseVerification(Algorithm algorithm) throws IllegalArgumentException {
            if (algorithm == null) {
                throw new IllegalArgumentException("The Algorithm cannot be null.");
            }
            this.algorithm = algorithm;
            this.expectedChecks = new ArrayList<>();
            this.customLeeways = new HashMap<>();
            this.defaultLeeway = 0;
        }

        @Override
        public Verification withIssuer(String... issuer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withSubject(String subject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withAudience(String... audience) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withAnyOfAudience(String... audience) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification acceptLeeway(long leeway) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification acceptExpiresAt(long leeway) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification acceptNotBefore(long leeway) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification acceptIssuedAt(long leeway) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification ignoreIssuedAt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withJWTId(String jwtId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaimPresence(String name) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withNullClaim(String name) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Boolean value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Integer value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Long value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Double value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, String value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Date value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, Instant value) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withClaim(String name, BiPredicate<Claim, DecodedJWT> predicate) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withArrayClaim(String name, String... items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withArrayClaim(String name, Integer... items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Verification withArrayClaim(String name, Long... items) throws IllegalArgumentException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public JWTVerifier build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JWTVerifier build(Clock clock) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getLeewayFor(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void addMandatoryClaimChecks() {
            long expiresAtLeeway = getLeewayFor(RegisteredClaims.EXPIRES_AT);
            long notBeforeLeeway = getLeewayFor(RegisteredClaims.NOT_BEFORE);
            long issuedAtLeeway = getLeewayFor(RegisteredClaims.ISSUED_AT);
            expectedChecks.add(constructExpectedCheck(RegisteredClaims.EXPIRES_AT, (claim, decodedJWT) -> assertValidInstantClaim(RegisteredClaims.EXPIRES_AT, claim, expiresAtLeeway, true)));
            expectedChecks.add(constructExpectedCheck(RegisteredClaims.NOT_BEFORE, (claim, decodedJWT) -> assertValidInstantClaim(RegisteredClaims.NOT_BEFORE, claim, notBeforeLeeway, false)));
            if (!ignoreIssuedAt) {
                expectedChecks.add(constructExpectedCheck(RegisteredClaims.ISSUED_AT, (claim, decodedJWT) -> assertValidInstantClaim(RegisteredClaims.ISSUED_AT, claim, issuedAtLeeway, false)));
            }
        }

        private boolean assertValidCollectionClaim(Claim claim, Object[] expectedClaimValue) {
            List<Object> claimArr;
            Object[] claimAsObject = claim.as(Object[].class);
            // Jackson uses 'natural' mapping which uses Integer if value fits in 32 bits.
            if (expectedClaimValue instanceof Long[]) {
                // convert Integers to Longs for comparison with equals
                claimArr = new ArrayList<>(claimAsObject.length);
                for (Object cao : claimAsObject) {
                    if (cao instanceof Integer) {
                        claimArr.add(((Integer) cao).longValue());
                    } else {
                        claimArr.add(cao);
                    }
                }
            } else {
                claimArr = Arrays.asList(claim.as(Object[].class));
            }
            List<Object> valueArr = Arrays.asList(expectedClaimValue);
            return claimArr.containsAll(valueArr);
        }

        private boolean assertValidInstantClaim(String claimName, Claim claim, long leeway, boolean shouldBeFuture) {
            Instant claimVal = claim.asInstant();
            Instant now = clock.instant().truncatedTo(ChronoUnit.SECONDS);
            boolean isValid;
            if (shouldBeFuture) {
                isValid = assertInstantIsFuture(claimVal, leeway, now);
                if (!isValid) {
                    throw new TokenExpiredException(String.format("The Token has expired on %s.", claimVal), claimVal);
                }
            } else {
                isValid = assertInstantIsLessThanOrEqualToNow(claimVal, leeway, now);
                if (!isValid) {
                    throw new IncorrectClaimException(String.format("The Token can't be used before %s.", claimVal), claimName, claim);
                }
            }
            return true;
        }

        private boolean assertInstantIsFuture(Instant claimVal, long leeway, Instant now) {
            return claimVal == null || now.minus(Duration.ofSeconds(leeway)).isBefore(claimVal);
        }

        private boolean assertInstantIsLessThanOrEqualToNow(Instant claimVal, long leeway, Instant now) {
            return !(claimVal != null && now.plus(Duration.ofSeconds(leeway)).isBefore(claimVal));
        }

        private boolean assertValidAudienceClaim(List<String> actualAudience, List<String> expectedAudience, boolean shouldContainAll) {
            if (actualAudience == null || expectedAudience == null) {
                return false;
            }
            if (shouldContainAll) {
                return actualAudience.containsAll(expectedAudience);
            } else {
                return !Collections.disjoint(actualAudience, expectedAudience);
            }
        }

        private void assertPositive(long leeway) {
            if (leeway < 0) {
                throw new IllegalArgumentException("Leeway value can't be negative.");
            }
        }

        private void assertNonNull(String name) {
            if (name == null) {
                throw new IllegalArgumentException("The Custom Claim's name can't be null.");
            }
        }

        private void addCheck(String name, BiPredicate<Claim, DecodedJWT> predicate) {
            expectedChecks.add(constructExpectedCheck(name, (claim, decodedJWT) -> {
                if (claim.isMissing()) {
                    throw new MissingClaimException(name);
                }
                return predicate.test(claim, decodedJWT);
            }));
        }

        private ExpectedCheckHolder constructExpectedCheck(String claimName, BiPredicate<Claim, DecodedJWT> check) {
            return new ExpectedCheckHolder() {

                @Override
                public String getClaimName() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public boolean verify(Claim claim, DecodedJWT decodedJWT) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
        }

        private boolean verifyNull(Claim claim, Object value) {
            return value == null && claim.isNull();
        }

        private boolean isNullOrEmpty(String[] args) {
            if (args == null || args.length == 0) {
                return true;
            }
            boolean isAllNull = true;
            for (String arg : args) {
                if (arg != null) {
                    isAllNull = false;
                    break;
                }
            }
            return isAllNull;
        }
    }

    @Override
    public DecodedJWT verify(String token) throws JWTVerificationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DecodedJWT verify(DecodedJWT jwt) throws JWTVerificationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void verifyAlgorithm(DecodedJWT jwt, Algorithm expectedAlgorithm) throws AlgorithmMismatchException {
        if (!expectedAlgorithm.getName().equals(jwt.getAlgorithm())) {
            throw new AlgorithmMismatchException("The provided Algorithm doesn't match the one defined in the JWT's Header.");
        }
    }

    private void verifyClaims(DecodedJWT jwt, List<ExpectedCheckHolder> expectedChecks) throws TokenExpiredException, InvalidClaimException {
        for (ExpectedCheckHolder expectedCheck : expectedChecks) {
            boolean isValid;
            String claimName = expectedCheck.getClaimName();
            Claim claim = jwt.getClaim(claimName);
            isValid = expectedCheck.verify(claim, jwt);
            if (!isValid) {
                throw new IncorrectClaimException(String.format("The Claim '%s' value doesn't match the required one.", claimName), claimName, claim);
            }
        }
    }
}
