public class Main {
    public static void main(String[] args) {

        // Create a new stack
        CustomStack<String> stack = new CustomStack<>();

        // Push elements
        stack.push("Ali");
        stack.push("Mohamed");
        stack.push("Yusuf");
        stack.push("Hasan");
        stack.push("zakariye");

        // Display
        System.out.println("Display stack after push:");
        stack.display();

        // Peek at the top element
        System.out.println("Peek top element: " + stack.peek());
        System.out.println();

        // Pop the top element
        System.out.println("Pop top element: " + stack.pop());
        System.out.println();

        // Display the stack after popping
        System.out.println("Display stack after pop:");
        stack.display();

        // Check if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());
        System.out.println();

        // Display Size of stack
        System.out.println("Stack size: " + stack.size());
        System.out.println();

        // Push a new element after popping
        stack.push("NewElement");
        System.out.println("Display stack after pushing 'NewElement':");
        stack.display();

        // Clear all elements
        stack.clear();
        System.out.println("Display stack after cleaning");
        stack.display();

    }
}
