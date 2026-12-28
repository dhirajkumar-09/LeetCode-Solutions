class Solution {
    public int waysToSplitArray(int[] nums) {
        if(nums[0]>=nums[1] && nums.length==2){
            return 1;
        }
        long total=0;
        for(int i=0; i<nums.length; i++){
            total+=nums[i];
        }
        long left=0;
        int count=0;
        long right=0;
        for(int i=0; i<nums.length-1;i++){
            left+=nums[i];
            right=total-left;
        if(left>=right){
            count++;
        }}
        return count;
    }
}