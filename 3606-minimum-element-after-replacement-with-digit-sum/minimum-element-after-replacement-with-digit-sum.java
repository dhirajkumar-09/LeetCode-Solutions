class Solution {
    public int minElement(int[] nums) {
        int idx = 0;
        int min = Integer.MAX_VALUE;
        for(int num : nums){
            int sum = 0;
            while(num > 0){
                int rem = num%10;
                sum += rem;
                num = num/10;
            }
            min = Math.min(min,sum);
        }
        return min;
       
    }
}