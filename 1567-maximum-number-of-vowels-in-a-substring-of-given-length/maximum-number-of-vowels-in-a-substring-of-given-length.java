class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        // Calculate vowels in first window
        for (int i = 0; i < k; i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' ||
                c == 'o' || c == 'u') {
                count++;
            }
        }
        int max = count;
        for (int i = k; i < s.length(); i++) {
            // Add incoming character
            char incoming = s.charAt(i);
            if (incoming == 'a' || incoming == 'e' ||
                incoming == 'i' || incoming == 'o' ||
                incoming == 'u') {
                count++;
            }
            // Remove outgoing character
            char outgoing = s.charAt(i - k);
            if (outgoing == 'a' || outgoing == 'e' ||
                outgoing == 'i' || outgoing == 'o' ||
                outgoing == 'u') {
                count--;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}