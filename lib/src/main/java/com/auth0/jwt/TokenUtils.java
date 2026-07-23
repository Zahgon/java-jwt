package com.auth0.jwt;

import com.auth0.jwt.exceptions.JWTDecodeException;

abstract class TokenUtils {

    static String[] splitToken(String token) throws JWTDecodeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JWTDecodeException wrongNumberOfParts(Object partCount) {
        return new JWTDecodeException(String.format("The token was expected to have 3 parts, but got %s.", partCount));
    }
}
