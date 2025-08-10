import javax.crypto.Cipher;
import java.io.InputStream;
import java.io.OutputStream;

public class FileUtils {

    public static void processFile(Cipher cipher, InputStream in, OutputStream out) throws Exception {
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = in.read(buffer)) != -1) {
            byte[] output = cipher.update(buffer, 0, bytesRead);
            if (output != null) {
                out.write(output);
            }
        }
        byte[] outputBytes = cipher.doFinal();
        if (outputBytes != null) {
            out.write(outputBytes);
        }
    }
}
