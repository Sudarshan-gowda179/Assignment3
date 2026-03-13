package Module6;

public class program5 {
    public static int findMissing(int[] arr, int n) {
        // Sum of first n natural numbers
        int totalSum = n * (n + 1) / 2;

        // Sum of elements present in the array
        int arraySum = 0;
        for (int num : arr) {
            arraySum += num;
        }

        // Missing number is the difference
        return totalSum - arraySum;
    }

    public static void main(String[] args) {
        int n = 5; // numbers from 1 to 5
        int[] arr = {1, 2, 3, 5}; // 4 is missing

        int missing = findMissing(arr, n);
        System.out.println("Missing number: " + missing);
    }

}
