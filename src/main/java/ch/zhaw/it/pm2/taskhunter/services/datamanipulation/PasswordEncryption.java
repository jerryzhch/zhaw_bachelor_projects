package ch.zhaw.it.pm2.taskhunter.services.datamanipulation;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * PasswordEncryption Class provides String hashing functionality with algorithm sha_256;
 * @author Agboola, Jeremiah (agboojer)
 */
public class PasswordEncryption {
    private static final Logger logger = Logger.getLogger(PasswordEncryption.class.getCanonicalName());
    public static String encryptPassword(String password) {
        String hashValue = null;
        try {
            hashValue = sha256Encryption(password);
            return hashValue;
        } catch (NoSuchAlgorithmException e) {
            logger.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }
    
    private static String sha256Encryption(String s) throws NoSuchAlgorithmException {
        final MessageDigest digest = MessageDigest.getInstance("SHA-256");
        final byte[] hashBytes = digest.digest(s.getBytes(StandardCharsets.UTF_8));
        String sha_256hex = bytesToHex(hashBytes);
        return sha_256hex;
    }

    private static String bytesToHex(byte[] hash) {
        StringBuffer hexString = new StringBuffer();
        for (int i = 0; i < hash.length; i++) {
            String hex = Integer.toHexString(0xff & hash[i]);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
