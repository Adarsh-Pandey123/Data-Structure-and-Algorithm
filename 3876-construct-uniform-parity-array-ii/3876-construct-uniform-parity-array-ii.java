class Solution {
    public boolean uniformArray(int[] nums1) {
        
        int j=Integer.MAX_VALUE;
        for(int i=0;i<nums1.length;i++){
            if((nums1[i]&1)==1){
                j=Math.min(j,nums1[i]);
            }
        }
        for(int i=0;i<nums1.length;i++){
           if((nums1[i]&1)==0 && j!=Integer.MAX_VALUE && nums1[i]<j){
            return false;
           }
        }
        return true;
    }
}