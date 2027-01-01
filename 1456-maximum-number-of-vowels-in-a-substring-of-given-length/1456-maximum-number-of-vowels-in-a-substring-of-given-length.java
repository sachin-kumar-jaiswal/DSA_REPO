class Solution {
    public int maxVowels(String s, int k) {
        int currentVowels = 0;

        // Step 1: Count vowels in the first window of size k
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                currentVowels++;
            }
        }

        int maxVowels = currentVowels;

        // Step 2: Slide the window across the rest of the string
        for (int i = k; i < s.length(); i++) {
            // Add the new character entering the window on the right
            if (isVowel(s.charAt(i))) {
                currentVowels++;
            }
            // Remove the character leaving the window on the left
            if (isVowel(s.charAt(i - k))) {
                currentVowels--;
            }
            // Track the maximum count seen so far
            maxVowels = Math.max(maxVowels, currentVowels);
        }

        return maxVowels;
    }

    // Helper method to check if a character is a vowel
    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}