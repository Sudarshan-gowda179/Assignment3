package Module6;

public class program3 {
    public static void main(String[] args) {
        // Declare and initialize the array
        int[] numbers = {10, 20, 30, 40, 50};

        // Variable to store the sum
        int sum = 0;

        // Loop through the array and add each element to sum
        for (int num : numbers) {
            sum += num;
        }

        // Print the result
        System.out.println("Sum of array elements: " + sum);
    }
}
