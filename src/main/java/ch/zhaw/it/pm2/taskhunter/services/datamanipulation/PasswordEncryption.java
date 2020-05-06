package ch.zhaw.it.pm2.taskhunter.services.datamanipulation;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordEncryption {

    public static String encryptPassword(String pass) throws NoSuchAlgorithmException {
        String hashToCheck = "8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92";
        final MessageDigest digest = MessageDigest.getInstance("SHA-256");
        final byte[] hashBytes = digest.digest(pass.getBytes(StandardCharsets.UTF_8));
        String sha_256hex = bytesToHex(hashBytes);
        System.out.println(sha_256hex);
        System.out.println(sha_256hex.equals(hashToCheck));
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
