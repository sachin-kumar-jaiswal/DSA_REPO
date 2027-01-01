class Solution {
    public int countGoodSubstrings(String s) {
        int count = 0;

        // Iterate through all possible substrings of length 3
        for (int i = 0; i <= s.length() - 3; i++) {
            char a = s.charAt(i);
            char b = s.charAt(i + 1);
            char c = s.charAt(i + 2);

            // A substring of length 3 has distinct characters if no two characters match
            if (a != b && b != c && a != c) {
                count++;
            }
        }

        return count;
    }
}