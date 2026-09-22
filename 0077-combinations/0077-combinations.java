class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result=new ArrayList<>();
        return sol(1,n,k,result,new ArrayList<>());
    }
    public static List<List<Integer>> sol(int a, int n, int k, List<List<Integer>> ans, List<Integer> list){
        if(list.size()==k){
            ans.add(new ArrayList<>(list));
        }
        for (int i=a;i<=n;i++){
            list.add(i);
            sol(i+1,n,k,ans,list);
            list.remove(list.size()-1);
        }
        return ans;
    }
}