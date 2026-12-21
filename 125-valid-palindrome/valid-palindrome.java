class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        int start = 0;
        int last = arr.length - 1;

        while (start < last) {
            while (start < last && !Character.isLetterOrDigit(arr[start])) {
                start++;
            }
            while (start < last && !Character.isLetterOrDigit(arr[last])) {
                last--;
            }

            if (Character.toLowerCase(arr[start]) != Character.toLowerCase(arr[last])) {
                return false;
            }
            start++;
            last--;
        }

        return true;
    }
}