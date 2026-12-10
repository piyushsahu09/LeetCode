class Solution {
    public int findNumbers(int[] nums) {
        int evenCount = 0;

        for (int num : nums) {
            int digits = countDigits(num);
            if (digits % 2 == 0) {
                evenCount++;
            }
        }

        return evenCount;
    }

    private int countDigits(int num) {
        if (num == 0) return 1;
        int count = 0;
        while (num > 0) {
            num /= 10;
            count++;
        }
        return count;
    }
}