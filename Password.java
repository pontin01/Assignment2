import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Password {
    public static String hashPassword(String string) {
        MessageDigest digest;

        try {
            // create a digest for hashing
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Password.java: hashPassword(): The hashing algorithm used was not found");
            throw new RuntimeException(e);
        }

        // get hashed hex string
        byte[] encodedHash = digest.digest(
            string.getBytes(StandardCharsets.UTF_8)
        );
        return bytesToHex(encodedHash);
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            // loop through all bytes and add to hexString
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
