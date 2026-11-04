class Solution {
    public int maxIceCream(int[] nums, int coins) {
        int c=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] count= new int[max+1];
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }
        int i=0;
        while(coins>=i && i<count.length){
            if(count[i]!=0){
                count[i]--;
                coins-=i;
                c++;
            }
            else{
                i++;
            }
        }
        return c;
    }
}