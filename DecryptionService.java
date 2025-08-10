import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class DecryptionService {

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    public static void decryptFile(String filePath, String password) throws Exception {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            byte[] iv = new byte[16];
            if (fis.read(iv) != 16) {
                throw new IllegalArgumentException("Invalid encrypted file format.");
            }
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            SecretKey key = KeyGeneratorUtil.getKeyFromPassword(password);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
            String outputFilePath = filePath.replace(".enc", "_dec");

            try (FileOutputStream fos = new FileOutputStream(outputFilePath)) {
                FileUtils.processFile(cipher, fis, fos);
            }
        }
    }
}
