import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.SecureRandom;

public class EncryptionService {

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    public static void encryptFile(String filePath, String password) throws Exception {
        SecretKey key = KeyGeneratorUtil.getKeyFromPassword(password);

        byte[] iv = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        try (FileInputStream fis = new FileInputStream(filePath);
             FileOutputStream fos = new FileOutputStream(filePath + ".enc")) {

            fos.write(iv);

            FileUtils.processFile(cipher, fis, fos);
        }
    }
}
