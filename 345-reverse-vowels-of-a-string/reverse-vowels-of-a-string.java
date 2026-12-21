class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int start = 0;
        int last = arr.length - 1;

        while (start < last) {
            // Move start forward until it finds a vowel
            while (start < last && !isVowel(arr[start])) {
                start++;
            }
            // Move last backward until it finds a vowel
            while (start < last && !isVowel(arr[last])) {
                last--;
            }

            // Swap the vowels
            char temp = arr[start];
            arr[start] = arr[last];
            arr[last] = temp;

            start++;
            last--;
        }

        return new String(arr);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}