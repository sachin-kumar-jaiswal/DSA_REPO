import java.util.Arrays;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        // 1. Sort width ascending; if widths are equal, sort height descending
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1];
            } else {
                return a[0] - b[0];
            }
        });

        // 2. Find the Longest Increasing Subsequence (LIS) on heights
        int[] dp = new int[envelopes.length];
        int len = 0;

        for (int[] envelope : envelopes) {
            int height = envelope[1];
            
            // Binary search for the insertion point of height in dp[0...len-1]
            int index = Arrays.binarySearch(dp, 0, len, height);
            if (index < 0) {
                index = -(index + 1);
            }
            
            dp[index] = height;
            if (index == len) {
                len++;
            }
        }

        return len;
    }
}