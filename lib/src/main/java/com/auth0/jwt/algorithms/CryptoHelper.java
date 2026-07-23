package com.auth0.jwt.algorithms;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;

/**
 * Class used to perform the signature hash calculations.
 * <p>
 * This class is thread-safe.
 */
class CryptoHelper {

    private static final byte JWT_PART_SEPARATOR = (byte) 46;

    /**
     * Verify signature for JWT header and payload.
     *
     * @param algorithm      algorithm name.
     * @param secretBytes    algorithm secret.
     * @param header         JWT header.
     * @param payload        JWT payload.
     * @param signatureBytes JWT signature.
     * @return true if signature is valid.
     * @throws NoSuchAlgorithmException if the algorithm is not supported.
     * @throws InvalidKeyException      if the given key is inappropriate for initializing the specified algorithm.
     */
    boolean verifySignatureFor(String algorithm, byte[] secretBytes, String header, String payload, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify signature for JWT header and payload.
     *
     * @param algorithm      algorithm name.
     * @param secretBytes    algorithm secret.
     * @param headerBytes    JWT header.
     * @param payloadBytes   JWT payload.
     * @param signatureBytes JWT signature.
     * @return true if signature is valid.
     * @throws NoSuchAlgorithmException if the algorithm is not supported.
     * @throws InvalidKeyException      if the given key is inappropriate for initializing the specified algorithm.
     */
    boolean verifySignatureFor(String algorithm, byte[] secretBytes, byte[] headerBytes, byte[] payloadBytes, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean verifySignatureFor(String algorithm, PublicKey publicKey, String header, String payload, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean verifySignatureFor(String algorithm, PublicKey publicKey, AlgorithmParameterSpec params, String header, String payload, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean verifySignatureFor(String algorithm, PublicKey publicKey, byte[] headerBytes, byte[] payloadBytes, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean verifySignatureFor(String algorithm, PublicKey publicKey, AlgorithmParameterSpec params, byte[] headerBytes, byte[] payloadBytes, byte[] signatureBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] createSignatureFor(String algorithm, PrivateKey privateKey, byte[] headerBytes, byte[] payloadBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] createSignatureFor(String algorithm, PrivateKey privateKey, AlgorithmParameterSpec params, byte[] headerBytes, byte[] payloadBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] createSignatureFor(String algorithm, byte[] secretBytes, byte[] headerBytes, byte[] payloadBytes) throws NoSuchAlgorithmException, InvalidKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] createSignatureFor(String algorithm, byte[] secretBytes, byte[] contentBytes) throws NoSuchAlgorithmException, InvalidKeyException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create signature using a private key.
     * To get the correct JWT Signature, ensure the content is in the format {HEADER}.{PAYLOAD}
     *
     * @param algorithm    algorithm name.
     * @param privateKey   the private key to use for signing.
     * @param contentBytes the content to be signed.
     * @return the signature bytes.
     * @throws NoSuchAlgorithmException if the algorithm is not supported.
     * @throws InvalidKeyException      if the given key is inappropriate for initializing the specified algorithm.
     * @throws SignatureException       if this signature object is not initialized properly
     *                                  or if this signature algorithm is unable to process the input data provided.
     */
    byte[] createSignatureFor(String algorithm, PrivateKey privateKey, byte[] contentBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] createSignatureFor(String algorithm, PrivateKey privateKey, AlgorithmParameterSpec params, byte[] contentBytes) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void setParameterIfPresent(Signature s, AlgorithmParameterSpec params) throws NoSuchAlgorithmException {
        if (params != null) {
            try {
                s.setParameter(params);
            } catch (InvalidAlgorithmParameterException e) {
                // Remapped to NoSuchAlgorithmException to keep the throws clause unchanged. The params
                // are library-controlled (see Algorithm#pssParams), so this branch is effectively
                // unreachable; it only fires if a provider rejects the fixed PSS spec entirely.
                throw new NoSuchAlgorithmException("The algorithm parameters are invalid for the signature algorithm.", e);
            }
        }
    }
}
