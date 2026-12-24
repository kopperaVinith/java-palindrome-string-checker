package Strings;
import java.util.Scanner;
import static java.lang.System.out;

public class PalindromeString {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        out.print("Enter a input string: ");
        String inputString = scanner.nextLine();

        String reversedString = "";
        for(int i = inputString.length() - 1; i >= 0; i--) {
            reversedString += inputString.charAt(i);
        }

        if(inputString.equals(reversedString)) {
            out.println("Given string is a palindrome.");
        } else  {
            out.println("Given string is not a palindrome.");
        }
    }
}
