# Stack Using Linked List (Java)

## Assignment
Implement a Stack using a manually created Singly Linked List.

## Files
- `Node.java` – node structure (`data` and `next`)
- `Stack.java` – `push`, `pop`, `peek`, `isEmpty`, `size`, and `display`
- `Main.java` – demonstrates all required operations
- `Challenge1.java` – reverse a string using Stack
- `Challenge2.java` – palindrome check using Stack
- `Challenge3.java` – reverse stack order using another Stack
- `Challenge4.java` – find the middle element by linked-list traversal

## Restrictions followed
The implementation does not use Java's built-in `Stack`, `ArrayList`, `LinkedList`, or any other collection framework.

## Compile and run
Open a terminal in this folder and run:

```bash
javac Node.java Stack.java Main.java
java Main
```

Run an additional challenge (after compiling all files):

```bash
javac *.java
java Challenge1
java Challenge2
java Challenge3
java Challenge4
```

## Notes
- `pop()` and `peek()` return `-1` when the stack is empty. Since `-1` can also be a valid element, the printed underflow/empty message distinguishes the empty case in this beginner assignment.
- `Challenge2` ignores spaces, punctuation, and letter case.
- `Challenge3` transfers all elements from the original stack into a second stack. The returned stack has the reversed top-to-bottom order; the original stack becomes empty.
- `Challenge4` uses the element at index `size / 2` from the top. For an even-sized stack, this is the lower middle (closer to the bottom).
