
class Solution {
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] arr = s.toCharArray();
        while (left < right) {
            if ("aeiouAEIOU".indexOf(arr[left]) != -1 &&
                "aeiouAEIOU".indexOf(arr[right]) != -1) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
            else if ("aeiouAEIOU".indexOf(arr[left]) == -1) {
                left++;
            }
            else {
                right--;
            }
        }
        return new String(arr);
    }
}
