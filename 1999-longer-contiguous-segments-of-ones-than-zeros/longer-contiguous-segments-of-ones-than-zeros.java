class Solution {
    public boolean checkZeroOnes(String s) {
        int count1=0;
        int count2=0;
        int max1=0;
        int max2=0;
        for(int i=0; i<s.length(); i++){
        if(s.charAt(i)=='1'){
            count1++;
            count2=0;
        }else{
        count2++;
        count1=0;
        }
       max1=Math.max(max1,count1);
        max2=Math.max(max2,count2);
    }
    return (max1>max2);
}}