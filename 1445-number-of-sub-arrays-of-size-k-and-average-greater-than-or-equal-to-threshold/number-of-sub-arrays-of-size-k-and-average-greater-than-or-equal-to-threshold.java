class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left=0;
        int sum=0;
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int i=0; i<k; i++){
            sum+=arr[i];
        }
        if(sum >= threshold * k) {
            count++;
        }
        for(int i=k; i<arr.length; i++){
            sum+=arr[i];
            sum-=arr[i-k];
            if(sum>=threshold*k){
            count++;
            }  
    }
    return count;
    }
}