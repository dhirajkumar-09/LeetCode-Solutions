import java.util.*;
class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=1; i<=s.length(); i++){
            char c=s.charAt(i-1);
            int a=26-(c-'a');
            sum+=a*i;
        }
        return sum;
    }
}