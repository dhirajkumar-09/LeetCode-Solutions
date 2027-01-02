class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int num = c - '0';
                set.add(num);
            }
        }
        if (set.size() < 2) {
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int second_l = Integer.MIN_VALUE;
        for (int num : set) {
            if (num > largest) {
                second_l = largest;
                largest = num;
            } else if (num > second_l && num != largest) {
                second_l = num;
            }
        }        
        return second_l;
    }
}
