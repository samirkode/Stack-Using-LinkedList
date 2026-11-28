// Challenge 4: Find the middle element by traversing the linked list.
// For an even number of elements, this returns the lower middle
// (the element closer to the bottom of the stack).
public class Challenge4 {
    public static int findMiddle(Stack stack) {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty; no middle element.");
            return -1;
        }

        int middleIndex = stack.size() / 2; // 0-based from the top
        Node current = getTopNode(stack);

        for (int i = 0; i < middleIndex; i++) {
            current = current.next;
        }
        return current.data;
    }

    // This helper uses a package-private accessor in Stack.
    private static Node getTopNode(Stack stack) {
        return stack.topNode();
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.print("Stack (top to bottom): ");
        stack.display();
        System.out.println("Middle element: " + findMiddle(stack));
    }
}
