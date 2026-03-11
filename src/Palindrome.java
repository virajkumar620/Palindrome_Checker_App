import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Palindrome_Checker_App {
    public static void main(String[] args) {
        // Input string
        String input = "madam";

        // Call recursive method
        boolean result = checkPalindrome(input, 0, input.length() - 1);

        // Print result
        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + result);
    }

    /**
     * Recursively checks whether a string is a palindrome
     * @param s input string
     * @param start starting index
     * @param end ending index
     * @return true if palindrome, otherwise false
     */
    private static boolean checkPalindrome(String s, int start, int end) {

        // Base condition
        if (start >= end) {
            return true;
        }

        // Check characters
        if (s.charAt(start) != s.charAt(end)) {
            return false;
        }

        // Recursive call
        return checkPalindrome(s, start + 1, end - 1);
    }
}