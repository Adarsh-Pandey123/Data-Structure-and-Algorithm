class Solution {
    public int smallestDivisor(int[] nums, int t) {
        int l=1;
        int h=0;
        for (int i = 0; i < nums.length; i++) {
            h=Math.max(h,nums[i]);
        }
        while (l<=h){
            int mid=l+(h-l)/2;
            if (sumd(nums,mid)>t){
                l=mid+1;
            }
            else {
                h=mid-1;
            }
        }
        return l;
    }
    static int sumd(int[] arr, int t){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=(arr[i]+t-1)/t;
        }
        return sum;
    }
}