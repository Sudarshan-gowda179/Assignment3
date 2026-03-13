package Module6;

public class program1 {
    public static void main(String[] args) {
        int[] arr = {25, 11, 7, 75, 56};

        // Assume first element is both min and max
        int smallest = arr[0];
        int largest = arr[0];

        // Traverse the array
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Smallest element: " + smallest);
        System.out.println("Largest element: " + largest);
    }
}
