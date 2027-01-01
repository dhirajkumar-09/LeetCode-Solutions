class Solution {
    public int residuePrefixes(String s) {
        HashSet<Character> uniq = new HashSet<>();
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            uniq.add(s.charAt(i));
            if (uniq.size() == (i + 1) % 3) 
                sum++;
            if (uniq.size() > 2) 
                break;
        }
        return sum;
    }
}