package Module9;

public class program1 {
    static void printNumbers(int current, int n) {
        if (current > n) {
            return; // Base case: stop when current exceeds n
        }
        System.out.print(current + " "); // Print current number
        printNumbers(current + 1, n);    // Recursive call with next number
    }

    public static void main(String[] args) {
        int n = 10; // You can change this value to test
        System.out.println("Printing numbers from 1 to " + n + ":");
        printNumbers(1, n);
    }
}
