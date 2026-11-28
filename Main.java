public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("\nStack: ");
        stack.display();

        System.out.println("Top element: " + stack.peek());

        stack.pop();

        System.out.print("\nStack after pop: ");
        stack.display();

        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());

        stack.pop();
        stack.pop();

        System.out.println("Is Empty: " + stack.isEmpty());

        // Test underflow condition.
        stack.pop();
    }
}
