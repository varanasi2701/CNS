import java.security.MessageDigest;
import java.util.Scanner;

public class MD5Hash {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();

        // Create MessageDigest instance for MD5
        MessageDigest md = MessageDigest.getInstance("MD5");

        // Convert input to bytes & generate hash
        byte[] digest = md.digest(input.getBytes());

        // Convert byte array to hex string
        StringBuilder hexString = new StringBuilder();
        for (byte b : digest) {
            hexString.append(String.format("%02x", b));
        }

        // Print the MD5 hash
        System.out.println("MD5 Digest : " + hexString.toString());
    }
}
