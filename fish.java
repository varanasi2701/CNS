import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class fish {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        // Read plaintext
        System.out.print("Enter plaintext : ");
        String plain = sc.nextLine();

        // Read key
        System.out.print("Enter key (4–16 chars) : ");
        String keyStr = sc.nextLine();

        // Convert key string to bytes
        byte[] keyBytes = keyStr.getBytes();
        SecretKeySpec key = new SecretKeySpec(keyBytes, "Blowfish");

        // Create cipher object for Blowfish
        Cipher cipher = Cipher.getInstance("Blowfish");

        // -------------------- ENCRYPTION --------------------
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(plain.getBytes());

        // Convert to Base64 to print easily
        String encText = Base64.getEncoder().encodeToString(encrypted);
        System.out.println("Encrypted Text : " + encText);

        // -------------------- DECRYPTION --------------------
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decoded = Base64.getDecoder().decode(encText);
        byte[] decrypted = cipher.doFinal(decoded);

        System.out.println("Decrypted Text : " + new String(decrypted));
    }
}
