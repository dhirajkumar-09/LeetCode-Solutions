import java.util.HashSet;
import java.util.Set;

class Solution {
    public int residuePrefixes(String s) {
        Set<Character> seen = new HashSet<>();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            seen.add(s.charAt(i));
            int prefixLength = i + 1;
            if (seen.size() == prefixLength % 3) {
                count++;
            }
        }
        return count;
    }
}
