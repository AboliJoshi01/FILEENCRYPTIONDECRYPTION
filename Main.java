import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("File Encryption & Decryption Tool");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine();  // consume newline

        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            if (choice == 1) {
                EncryptionService.encryptFile(filePath, password);
                System.out.println("File encrypted successfully: " + filePath + ".enc");
            } else if (choice == 2) {
                DecryptionService.decryptFile(filePath, password);
                System.out.println("File decrypted successfully: " + filePath.replace(".enc", "_dec"));
            } else {
                System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.err.println("Operation failed: " + e.getMessage());
            e.printStackTrace();
        }

        sc.close();
    }
}
