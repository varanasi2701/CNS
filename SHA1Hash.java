import java.security.MessageDigest;
import java.util.Scanner;

public class SHA1Hash {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();

        // Create MessageDigest object for SHA-1
        MessageDigest md = MessageDigest.getInstance("SHA-1");

        // Convert input string to bytes & hash it
        byte[] messageDigest = md.digest(input.getBytes());

        // Convert byte array into hex string manually
        StringBuilder hexString = new StringBuilder();
        for (byte b : messageDigest) {
            hexString.append(String.format("%02x", b));
        }

        // Print SHA-1 digest
        System.out.println("SHA-1 Digest : " + hexString.toString());
    }
}
