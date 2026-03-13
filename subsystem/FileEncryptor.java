package subsystem;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

public class FileEncryptor {
    public String encrypt(String plainText) {
        return Base64.getEncoder().encodeToString(plainText.getBytes(StandardCharsets.UTF_8));
    }

    public String decrypt(String encryptedText) {
        byte[] decoded = Base64.getDecoder().decode(encryptedText);
        return new String(decoded, StandardCharsets.UTF_8);
    }
}
