package Module8Strings;

public class program5 {
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        int num = 8; // You can change this value to test other numbers

        if (isPowerOfTwo(num)) {
            System.out.println(num + " is a power of 2");
        } else {
            System.out.println(num + " is NOT a power of 2");
        }
    }
}
