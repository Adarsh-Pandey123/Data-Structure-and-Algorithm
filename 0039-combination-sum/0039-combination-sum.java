class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        cs(candidates,target,0,new ArrayList<>(),ans);
        return ans;
    }
    static void cs(int[] c,int t,int i,List<Integer> curr,List<List<Integer>> ans){
        if (t==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if (t<0 || i>=c.length){
            return;
        }
        curr.add(c[i]);
        cs(c,t-c[i],i,curr,ans);
        curr.remove(curr.size()-1);
        cs(c,t,i+1,curr,ans);
    }
}