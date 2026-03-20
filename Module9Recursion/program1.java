package Module9Recursion;

public class program1 {
    static void printNumbers(int n) {
        if (n == 0) {
            return; // base case: stop when n reaches 0
        }
        System.out.print(n + " "); // print current number
        printNumbers(n - 1);       // recursive call with n-1
    }

    public static void main(String[] args) {
        int n = 5; // you can change this value
        System.out.println("Printing numbers from " + n + " to 1:");
        printNumbers(n);
    }
}
