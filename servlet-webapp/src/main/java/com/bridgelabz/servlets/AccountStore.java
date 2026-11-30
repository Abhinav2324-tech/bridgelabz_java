/*
 * Stores and looks up the servlet application's account details.
 */
package com.bridgelabz.servlets;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class AccountStore {
    static final AccountStore INSTANCE = new AccountStore();
    private final SecureRandom random = new SecureRandom();
    private final ConcurrentMap<String, Credentials> accounts = new ConcurrentHashMap<>();

    private AccountStore() {
        // Store the values needed by the account store.
        register("Narayan", "BridgeLabz1!");
    }

    boolean register(String name, String password) {
        if (accounts.containsKey(name)) {
            return false;
        }
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return accounts.putIfAbsent(name, new Credentials(salt, deriveHash(password, salt))) == null;
    }

    boolean matches(String name, String password) {
        Credentials credentials = accounts.get(name);
        return credentials != null
                && MessageDigest.isEqual(credentials.hash(), deriveHash(password, credentials.salt()));
    }

    private static byte[] deriveHash(String password, byte[] salt) {
        // Look up the encoded used by this operation.
        char[] characters = password.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(characters, salt, 600_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Unable to hash the password", exception);
        } finally {
            spec.clearPassword();
            Arrays.fill(characters, '\0');
        }
    }

    private record Credentials(byte[] salt, byte[] hash) {
    }
}
