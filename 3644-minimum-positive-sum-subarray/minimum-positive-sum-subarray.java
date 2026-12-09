import java.util.*;
class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            Queue<Integer> q = new LinkedList<>();
            int sum = 0;
            for (int j = i; j < nums.size() && q.size() < r; j++) {
                q.add(nums.get(j));
                sum += nums.get(j);
                if (q.size() >= l && sum > 0) {
                    min = Math.min(min, sum);
                }
            }
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }
}