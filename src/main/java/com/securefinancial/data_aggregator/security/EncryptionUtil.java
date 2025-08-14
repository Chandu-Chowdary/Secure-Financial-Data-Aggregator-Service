package com.securefinancial.data_aggregator.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Utility class for encryption and decryption operations.
 * This is a placeholder for actual robust encryption logic.
 */
public class EncryptionUtil {

    /**
     * Placeholder for encrypting a string.
     * In a real application, this would use strong encryption algorithms.
     *
     * @param data The string to encrypt.
     * @return A Base64 encoded string representing the encrypted data.
     */
    public static String encrypt(String data) {
        if (data == null || data.isEmpty()) {
            return data;
        }
        // Simple Base64 encoding for demonstration purposes only.
        // DO NOT use this for actual security in production.
        return Base64.getEncoder().encodeToString(data.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Placeholder for decrypting a string.
     * In a real application, this would use strong decryption algorithms.
     *
     * @param encryptedData The Base64 encoded string to decrypt.
     * @return The decrypted string.
     */
    public static String decrypt(String encryptedData) {
        if (encryptedData == null || encryptedData.isEmpty()) {
            return encryptedData;
        }
        // Simple Base64 decoding for demonstration purposes only.
        return new String(Base64.getDecoder().decode(encryptedData), StandardCharsets.UTF_8);
    }

    /**
     * Generates an MD5 hash of the input string.
     * For demonstration; prefer stronger hashing algorithms like SHA-256 for passwords.
     *
     * @param data The string to hash.
     * @return The MD5 hash as a hexadecimal string.
     */
    public static String generateMd5Hash(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashInBytes = md.digest(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashInBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }
}
