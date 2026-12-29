import java.util.*;

class Solution {
    public boolean judgeSquareSum(int c) {
        ArrayList<Long> squares = new ArrayList<>();
        for (long i = 0; i * i <= c; i++) {
            squares.add(i * i);
        }
        int left = 0;
        int right = squares.size() - 1;
        while (left <= right) {
            long sum = squares.get(left) + squares.get(right);
            if (sum == c) {
                return true;
            } else if (sum < c) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }
}
