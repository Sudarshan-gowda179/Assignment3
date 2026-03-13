package Module7;

import java.util.Scanner;

public class program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example array
        int[] arr = {10, 25, 30, 45, 50, 75};

        System.out.print("Enter the element to search: ");
        int key = sc.nextInt();

        int position = linearSearch(arr, key);

        if (position == -1) {
            System.out.println("Element " + key + " not found in the array.");
        } else {
            System.out.println("Element " + key + " found at position " + position);
        }

        sc.close();
    }

    // Linear Search method
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // return index if found
            }
        }
        return -1; // return -1 if not found
    }
}
