// Challenge 3: Reverse the order of elements using another Stack.
// The returned stack contains the elements in reverse order.
public class Challenge3 {
    public static Stack reverseUsingAnotherStack(Stack original) {
        Stack reversed = new Stack();

        while (!original.isEmpty()) {
            reversed.push(original.pop());
        }
        return reversed;
    }

    public static void main(String[] args) {
        Stack original = new Stack();
        original.push(10);
        original.push(20);
        original.push(30);

        System.out.print("Original stack (top to bottom): ");
        original.display();

        Stack reversed = reverseUsingAnotherStack(original);
        System.out.print("Reversed stack (top to bottom): ");
        reversed.display();
    }
}
