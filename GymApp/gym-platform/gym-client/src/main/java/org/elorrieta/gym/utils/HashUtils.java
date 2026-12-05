/*
 * Copyright 2026 DAM Development Team
 *
 * Project: GymApp
 * Authors:
 * - Hajar Nassit
 * - Hanae El Hasnaoui
 * - Mohammed Aouragh 
 * - Brayan
 */
package org.elorrieta.gym.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import org.apache.commons.lang3.StringUtils;

/** Helps to hash passwords so they are not stored as plain text. */
public final class HashUtils {

    public static final int LONGITUD = 64;

    private static final String ALGORITMO = "SHA-256";
    private static final String SEPARADOR = ":";

    private HashUtils() {}

    /**
     * Returns the SHA-256 hash of the email and password in hexadecimal. The email
     * makes the hash different for users with the same password. To check a
     * password, hash it again and compare the results.
     */
    public static String sha256(String email, String contrasena) {
        String texto = StringUtils.trimToEmpty(email).toLowerCase(Locale.ROOT) + SEPARADOR + contrasena;
        String hash;

        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITMO);
            hash = HexFormat.of().formatHex(digest.digest(texto.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(ALGORITMO + " is not available in this Java", e);
        }

        return hash;
    }
}
