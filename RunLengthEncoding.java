import java.util.Scanner;

public class RunLengthEncoding {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.next(); // Read input string
        scanner.close();

        if (str.length() == 0) {
            System.out.println("Empty string provided.");
            return;
        }

        char prevChar = str.charAt(0); // Initialize with the first character
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            char currChar = str.charAt(i);

            if (prevChar == currChar) {
                count++; // Increment count if the current character matches the previous one
            } else {
                System.out.print(prevChar + "" + count); // Print the previous character and its count
                count = 1; // Reset count for the new character
                prevChar = currChar; // Update the previous character
            }
        }

        // Print the last character and its count
        System.out.print(prevChar + "" + count);
    }
}