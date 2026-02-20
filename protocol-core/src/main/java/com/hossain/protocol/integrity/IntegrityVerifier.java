package com.hossain.protocol.integrity;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * SHA-256 integrity verification for individual chunks and whole files.
 */
public class IntegrityVerifier {

    private static final String ALGORITHM = "SHA-256";

    public byte[] hash(byte[] data) {
        try {
            return MessageDigest.getInstance(ALGORITHM).digest(data);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }

    public boolean verify(byte[] data, byte[] expectedHash) {
        byte[] actual = hash(data);
        return MessageDigest.isEqual(actual, expectedHash);
    }
}
