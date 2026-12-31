class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) {
            return s;
        }

        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindromes (single center)
            int[] odd = expand(s, i, i);
            if (odd[1] > maxLen) {
                start = odd[0];
                maxLen = odd[1];
            }

            // Even-length palindromes (gap center)
            int[] even = expand(s, i, i + 1);
            if (even[1] > maxLen) {
                start = even[0];
                maxLen = even[1];
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int[] expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return new int[]{left + 1, right - left - 1};
    }
}
