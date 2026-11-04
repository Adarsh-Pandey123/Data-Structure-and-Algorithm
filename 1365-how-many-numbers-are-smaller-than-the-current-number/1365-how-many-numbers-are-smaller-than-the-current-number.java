class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] count= new int[max+1];
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }
        int[] ans=new int [nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=sum(nums,count,nums[i]);
        }
        return ans;
    }
    static int sum(int[] nums,int[] count, int t){
        int c=0;
        for(int i=0;i<t && i<count.length;i++){
            c+=count[i];
        }
        return c;
    }
}