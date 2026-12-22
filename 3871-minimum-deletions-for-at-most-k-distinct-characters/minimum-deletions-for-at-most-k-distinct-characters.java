class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        if(map.size() <= k) {
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int count = 0;
        for(int i = 0; i < list.size() - k; i++) {
            count += list.get(i);
        }
       return count;
    }
}