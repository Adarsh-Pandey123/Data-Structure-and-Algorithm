class Solution {
    public int[] singleNumber(int[] nums) {
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        int a=0;
        int b=0;
        int bit=xor&(-xor);
        for(int j=0;j<nums.length;j++){
            if((nums[j] & bit)==0){
                a^=nums[j];
            }
            else{
                b^=nums[j];
            }
        }
        return new int[]{a,b};
    }
}