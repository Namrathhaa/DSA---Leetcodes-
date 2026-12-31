class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int delta = shift[2] == 1 ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        StringBuilder result = new StringBuilder(n);
        int runningShift = 0;

        for (int i = 0; i < n; i++) {
            runningShift += diff[i];
            int netShift = ((runningShift % 26) + 26) % 26;
            char original = s.charAt(i);
            char shifted = (char) ('a' + (original - 'a' + netShift) % 26);
            result.append(shifted);
        }

        return result.toString();
    }
}
