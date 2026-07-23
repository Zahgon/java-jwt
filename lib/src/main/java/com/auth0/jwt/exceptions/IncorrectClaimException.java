package com.auth0.jwt.exceptions;

import com.auth0.jwt.interfaces.Claim;

/**
 * This exception is thrown when the expected value is not found while verifying the Claims.
 */
public class IncorrectClaimException extends InvalidClaimException {

    private final String claimName;

    private final Claim claimValue;

    /**
     * Used internally to construct the IncorrectClaimException which is thrown when there is verification
     * failure for a Claim that exists.
     *
     * @param message The error message
     * @param claimName The Claim name for which verification failed
     * @param claim The Claim value for which verification failed
     */
    public IncorrectClaimException(String message, String claimName, Claim claim) {
        super(message);
        this.claimName = claimName;
        this.claimValue = claim;
    }

    public String getClaimName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Claim getClaimValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
