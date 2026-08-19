class Solution {
    public int maxArea(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        int max = 0;
        while (i < j) {
            int a = 0;
            if (arr[i] < arr[j]) {
                a=arr[i];
                i++;
            } else {
                a=arr[j];
                j--;
            }
            max=Math.max(max,(a*(j-i+1)));
    
        }
        return max;
    }
}