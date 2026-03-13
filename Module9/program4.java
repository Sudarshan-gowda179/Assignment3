package Module9;

public class program4 {
    public static void generateSubsets(int[] nums) {
        int n = nums.length;
        int totalSubsets = 1 << n; // 2^n subsets

        System.out.println("All subsets:");
        for (int mask = 0; mask < totalSubsets; mask++) {
            System.out.print("{ ");
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    System.out.print(nums[i] + " ");
                }
            }
            System.out.println("}");
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3}; // Example set
        generateSubsets(nums);
    }
}
