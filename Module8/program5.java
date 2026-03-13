package Module8;

public class program5 {
    public static void main(String[] args) {
        int num = 29; // Example number
        int count = 0;

        int temp = num;
        while (temp > 0) {
            count += (temp & 1); // Check last bit
            temp >>= 1;          // Right shift
        }

        System.out.println("Number: " + num);
        System.out.println("Binary Representation: " + Integer.toBinaryString(num));
        System.out.println("Number of set bits: " + count);
    }
}
