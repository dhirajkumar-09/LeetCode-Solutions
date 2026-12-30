class Solution {
    public int minElement(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0; 
            String str = String.valueOf(nums[i]);
            for (char c : str.toCharArray()) { 
                int d = c - '0';
                sum += d;
            }   
            min = Math.min(min, sum); 
        }        
        return min;
    }
}
