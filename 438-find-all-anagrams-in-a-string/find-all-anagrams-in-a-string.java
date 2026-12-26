import java.util.*;
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map1 = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        for (char c : p.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            map1.put(rightChar, map1.getOrDefault(rightChar, 0) + 1);
            if (right - left + 1 > p.length()) {
                char leftChar = s.charAt(left);
                map1.put(leftChar, map1.get(leftChar) - 1);
                if (map1.get(leftChar) == 0) {
                    map1.remove(leftChar);
                }
                left++;
            }
            if (map1.equals(map)) {
                result.add(left);
            }
        }
        return result;
    }
}