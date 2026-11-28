// Challenge 2: Check whether a string is a palindrome using Stack.
// This version ignores spaces, punctuation, and letter case.
public class Challenge2 {
    public static boolean isPalindrome(String input) {
        StringBuilder cleaned = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch));
            }
        }

        Stack stack = new Stack();
        for (int i = 0; i < cleaned.length(); i++) {
            stack.push(cleaned.charAt(i));
        }

        for (int i = 0; i < cleaned.length(); i++) {
            if (cleaned.charAt(i) != (char) stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String text = "Madam";
        System.out.println("String: " + text);
        System.out.println("Palindrome: " + isPalindrome(text));
    }
}
