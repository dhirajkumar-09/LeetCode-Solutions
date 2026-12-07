import java.util.*;
class Solution {
    public int sumOfSquares(int[] nums) {
        int sum=0;
        int l=nums.length;

        for(int i=1; i<=nums.length; i++){
            if(l%i==0){
                sum+=Math.pow(nums[i-1],2);    // 0 based indexing on array
            }
        }
        return sum;
    }
}