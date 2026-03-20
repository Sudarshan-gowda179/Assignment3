package Module11;
    class Stack {
        private int[] arr;
        private int top;
        private int capacity;

        // Constructor to initialize stack
        public Stack(int size) {
            arr = new int[size];
            capacity = size;
            top = -1;
        }

        // Push operation
        public void push(int x) {
            if (isFull()) {
                System.out.println("Stack Overflow");
                return;
            }
            arr[++top] = x;
            System.out.println("Pushed " + x);
        }

        // Pop operation
        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            return arr[top--];
        }

        // Peek operation
        public int peek() {
            if (!isEmpty()) {
                return arr[top];
            } else {
                System.out.println("Stack is empty");
                return -1;
            }
        }

        // Utility methods
        public boolean isEmpty() {
            return top == -1;
        }

        public boolean isFull() {
            return top == capacity - 1;
        }

        // Display stack elements
        public void printStack() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return;
            }
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public class program1 {

        public static void main(String[] args) {
            Stack stack = new Stack(5);

            stack.push(10);
            stack.push(20);
            stack.push(30);
            stack.printStack();

            System.out.println("Top element is: " + stack.peek());

            System.out.println("Popped element: " + stack.pop());
            stack.printStack();

            stack.push(40);
            stack.push(50);
            stack.push(60); // This will cause overflow
            stack.printStack();
        }
    }

