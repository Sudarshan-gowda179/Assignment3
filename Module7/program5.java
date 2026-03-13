package Module7;

public class program5 {
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // return index if found
            }
        }
        return -1; // not found
    }

    // Binary Search (array must be sorted)
    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                return mid; // return index if found
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12, 14};
        int key = 10;

        int linearResult = linearSearch(arr, key);
        int binaryResult = binarySearch(arr, key);

        System.out.println("Array: [2, 4, 6, 8, 10, 12, 14]");
        System.out.println("Searching for: " + key);

        if (linearResult != -1)
            System.out.println("Linear Search: Found at index " + linearResult);
        else
            System.out.println("Linear Search: Not Found");

        if (binaryResult != -1)
            System.out.println("Binary Search: Found at index " + binaryResult);
        else
            System.out.println("Binary Search: Not Found");
    }
}
