package ch.zhaw.it.pm2.taskhunter.passwordencryptiontests;

import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.PasswordEncryption;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PasswordEncryptionTest {
    private String hashToCompare = "8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92";
    @Test
    void correctPasswordHash() {
        assertEquals(PasswordEncryption.encryptPassword("123456"), hashToCompare);
    }
}
