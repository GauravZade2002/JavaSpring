import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.spec.KeySpec;
import java.util.Base64;

public class OtpDecryptor {

    // Must match JS: 200000 iterations, 256-bit key
    private static final int ITERATIONS = 200_000;
    private static final int KEY_LENGTH = 256;
    private static final int GCM_TAG_LENGTH = 128; // bits

    public static String decryptOtp(String base64Input, String passphrase) throws Exception {
        byte[] allBytes = Base64.getDecoder().decode(base64Input);

        // Extract salt (16 bytes), iv (12 bytes), ciphertext (rest)
        byte[] salt = new byte[16];
        byte[] iv = new byte[12];
        byte[] ciphertext = new byte[allBytes.length - salt.length - iv.length];

        System.arraycopy(allBytes, 0, salt, 0, salt.length);
        System.arraycopy(allBytes, salt.length, iv, 0, iv.length);
        System.arraycopy(allBytes, salt.length + iv.length, ciphertext, 0, ciphertext.length);

        // Derive key using PBKDF2WithHmacSHA256
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");

        // Decrypt with AES/GCM/NoPadding
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec params = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, params);

        byte[] plainBytes = cipher.doFinal(ciphertext);
        return new String(plainBytes, StandardCharsets.UTF_8);
    }

    // Quick test
    public static void main(String[] args) throws Exception {
        String encryptedBase64 = "Uj74KrAmTNBuubFlQ/EF6t8aW8cgMiVPssz8UH4UbWIw2PwVG0QbzuGV/ZyMSZ6WmZM=";
        String passphrase = "gaurav";

        String decrypted = decryptOtp(encryptedBase64, passphrase);
        System.out.println("Decrypted OTP = " + decrypted);
    }
}
