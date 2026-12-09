class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Pass 1: Put each number x (1 <= x <= n) at index x - 1
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                // Swap nums[i] to its target index (nums[i] - 1)
                int targetIndex = nums[i] - 1;
                int temp = nums[i];
                nums[i] = nums[targetIndex];
                nums[targetIndex] = temp;
            }
        }

        // Pass 2: Find the first index that doesn't hold i + 1
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // All numbers 1..n are present
        return n + 1;
    }
}