package Module9Recursion;

public class program4 {
    public static void generateBinaryStrings(int n, String prefix) {
        // Base case: if length becomes n, print the string
        if (prefix.length() == n) {
            System.out.println(prefix);
            return;
        }

        // Recursive case: append '0' and '1'
        generateBinaryStrings(n, prefix + "0");
        generateBinaryStrings(n, prefix + "1");
    }

    public static void main(String[] args) {
        int n = 3; // You can change this value
        System.out.println("All binary strings of length " + n + ":");
        generateBinaryStrings(n, "");
    }
}
