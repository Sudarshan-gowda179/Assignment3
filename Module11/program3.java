package Module11;
import java.util.Stack;

    class program3 {

        // Function to reverse a stack using another stack
        public static Stack<Integer> reverse(Stack<Integer> original) {
            Stack<Integer> reversed = new Stack<>();
            while (!original.isEmpty()) {
                reversed.push(original.pop());
            }
            return reversed;
        }

        public static void main(String[] args) {
            Stack<Integer> stack = new Stack<>();

            // Push elements into stack
            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.push(40);

            System.out.println("Original Stack: " + stack);

            // Reverse the stack
            Stack<Integer> reversedStack = reverse(stack);

            System.out.println("Reversed Stack: " + reversedStack);
        }
}
