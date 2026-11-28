// Challenge 1: Reverse a string using the custom Stack.
public class Challenge1 {
    public static String reverseString(String input) {
        Stack stack = new Stack();

        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append((char) stack.pop());
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        String text = "HELLO";
        System.out.println("Original: " + text);
        System.out.println("Reversed: " + reverseString(text));
    }
}
