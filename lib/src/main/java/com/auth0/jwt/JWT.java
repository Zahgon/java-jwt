package com.auth0.jwt;

import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.impl.JWTParser;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Verification;

/**
 * Exposes all the JWT functionalities.
 */
@SuppressWarnings("WeakerAccess")
public class JWT {

    private final JWTParser parser;

    /**
     * Constructs a new instance of the JWT library. Use this if you need to decode many JWT
     * tokens on the fly and do not wish to instantiate a new parser for each invocation.
     */
    public JWT() {
        parser = new JWTParser();
    }

    public DecodedJWT decodeJwt(String token) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DecodedJWT decode(String token) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Verification require(Algorithm algorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JWTCreator.Builder create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
