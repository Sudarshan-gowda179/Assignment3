package Module9Recursion;

public class program2 {
    static int sumDigits(int n) {
        // Base case: when number becomes 0
        if (n == 0) {
            return 0;
        }
        // Recursive step: last digit + sum of remaining digits
        return (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        int number = 12345;  // Example number
        int result = sumDigits(number);
        System.out.println("The sum of digits of " + number + " is: " + result);
    }
}
