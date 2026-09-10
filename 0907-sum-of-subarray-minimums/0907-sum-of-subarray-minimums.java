class Solution {
    public int sumSubarrayMins(int[] nums) {
        /*int ans=0;
        for(int i=0;i<nums.length;i++){
            int min=Integer.MAX_VALUE;
            for(int j=i;j<nums.length;j++){
                min=Math.min(min,nums[j]);
                ans+=min;
            }
        }
        return ans;*/
        int n=nums.length;
        int[] prev=new int[n];
        int[] next=new int[n];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && nums[s.peek()]>nums[i]){
                s.pop();
            }
            if(s.isEmpty()){
                prev[i]=-1;
            }else{
                prev[i]=s.peek();
            }
            s.push(i);
        }
        s.clear();
        // now for next array
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]>=nums[i]){
                s.pop();
            }
            if(s.isEmpty()){
                next[i]=n;
            }else{
                next[i]=s.peek();
            }
            s.push(i);
        }
        //calculation
        long ans=0;
        long mod=1000000007;
        for(int i=0;i<n;i++){
            long l=i-prev[i];
            long r=next[i]-i;
            ans=(ans+(long)nums[i]*l*r)%mod;
        }
        return (int)ans;
    }
}