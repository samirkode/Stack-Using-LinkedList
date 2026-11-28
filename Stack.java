// Stack implementation using a manually created singly linked list.
// No built-in Stack or collection framework is used.
public class Stack {
    private Node top;
    private int count;

    public Stack() {
        top = null;
        count = 0;
    }

    // Inserts an element at the top of the stack.
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
        System.out.println(data + " inserted");
    }

    // Removes and returns the top element.
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1; // Sentinel value; -1 can also be a valid stack element.
        }

        int removed = top.data;
        top = top.next;
        count--;
        System.out.println(removed + " removed");
        return removed;
    }

    // Returns the top element without removing it.
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return count;
    }

    // Package-private access for the linked-list middle-element challenge.
    Node topNode() {
        return top;
    }

    // Displays elements from top to bottom.
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
