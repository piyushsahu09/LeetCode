class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        // 1. Store all unique elements from nums1
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        // 2. Keep only elements from nums2 that also appear in set1
        Set<Integer> intersect = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersect.add(num);
            }
        }

        // 3. Convert Set<Integer> back into a primitive int[]
        int[] result = new int[intersect.size()];
        int i = 0;
        for (int num : intersect) {
            result[i++] = num;
        }

        return result;
    }
}