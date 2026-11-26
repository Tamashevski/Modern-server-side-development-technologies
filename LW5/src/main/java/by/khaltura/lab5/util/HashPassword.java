package by.khaltura.lab5.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class HashPassword {

    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 65_536;
    private static final int SALT_LENGTH = 16;
    private static final int HASH_BITS = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    private HashPassword() {
    }

    public static byte[] getHash(String password) {
        byte[] salt = new byte[SALT_LENGTH];
        RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password, salt);
        byte[] result = new byte[SALT_LENGTH + hash.length];
        System.arraycopy(salt, 0, result, 0, SALT_LENGTH);
        System.arraycopy(hash, 0, result, SALT_LENGTH, hash.length);
        return result;
    }

    public static boolean check(String password, byte[] stored) {
        if (password == null || stored == null || stored.length <= SALT_LENGTH) {
            return false;
        }
        byte[] salt = Arrays.copyOfRange(stored, 0, SALT_LENGTH);
        byte[] expected = Arrays.copyOfRange(stored, SALT_LENGTH, stored.length);

        return MessageDigest.isEqual(expected, pbkdf2(password, salt));
    }

    private static byte[] pbkdf2(String password, byte[] salt) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance(ALGORITHM).generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException("Алгоритм хэширования недоступен", e);
        } finally {
            spec.clearPassword();
        }
    }
}
