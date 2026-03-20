package Module9Recursion;

public class program3 {
    public static int power(int a, int b) {
        if (b == 0) {
            return 1; // base case: anything raised to 0 is 1
        } else {
            return a * power(a, b - 1); // recursive step
        }
    }

    public static void main(String[] args) {
        int base = 2;
        int exponent = 5;

        int result = power(base, exponent);
        System.out.println(base + "^" + exponent + " = " + result);
    }
}
