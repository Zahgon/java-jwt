package com.auth0.jwt.algorithms;

import com.auth0.jwt.exceptions.SignatureGenerationException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.ECDSAKeyProvider;
import com.auth0.jwt.interfaces.RSAKeyProvider;
import java.security.interfaces.*;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/**
 * The Algorithm class represents an algorithm to be used in the Signing or Verification process of a Token.
 * <p>
 * This class and its subclasses are thread-safe.
 */
@SuppressWarnings("WeakerAccess")
public abstract class Algorithm {

    private final String name;

    private final String description;

    public static Algorithm RSA256(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA256(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA256(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA256PSS(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA256PSS(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA256PSS(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384PSS(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384PSS(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA384PSS(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512PSS(RSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512PSS(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm RSA512PSS(RSAKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static PSSParameterSpec pssParams(String hashAlgorithm, MGF1ParameterSpec mgf1Spec, int saltLength) {
        // JWA (RFC 7518 §3.5) mandates MGF1 with the same hash as the digest and a salt length equal to
        // the hash output size (32/48/64 bytes for SHA-256/384/512). Trailer field is the fixed value 1.
        return new PSSParameterSpec(hashAlgorithm, "MGF1", mgf1Spec, saltLength, 1);
    }

    public static Algorithm HMAC256(String secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm HMAC256(byte[] secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm HMAC384(String secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm HMAC384(byte[] secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm HMAC512(String secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm HMAC512(byte[] secret) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA256(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA256(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA256(ECKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA384(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA384(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA384(ECKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA512(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA512(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm ECDSA512(ECKey key) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Algorithm none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Algorithm(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getSigningKeyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify the given token using this Algorithm instance.
     *
     * @param jwt the already decoded JWT that it's going to be verified.
     * @throws SignatureVerificationException if the Token's Signature is invalid,
     *                                        meaning that it doesn't match the signatureBytes,
     *                                        or if the Key is invalid.
     */
    public abstract void verify(DecodedJWT jwt) throws SignatureVerificationException;

    public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sign the given content using this Algorithm instance.
     * To get the correct JWT Signature, ensure the content is in the format {HEADER}.{PAYLOAD}
     *
     * @param contentBytes an array of bytes representing the base64 encoded content
     *                     to be verified against the signature.
     * @return the signature in a base64 encoded array of bytes
     * @throws SignatureGenerationException if the Key is invalid.
     */
    public abstract byte[] sign(byte[] contentBytes) throws SignatureGenerationException;
}
