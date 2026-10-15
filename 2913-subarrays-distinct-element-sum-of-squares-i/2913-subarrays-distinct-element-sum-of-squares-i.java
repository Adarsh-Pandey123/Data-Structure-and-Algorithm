/*class Solution {
    public int sumCounts(List<Integer> nums) {
        int ans=0;
        for (int i=0;i<nums.size();i++){
            int count=0;
            List<Integer> list=new ArrayList<>();
            for (int j=i;j<nums.size();j++){
                if(!list.contains(nums.get(j))){
                    count++;
                }
                list.add(nums.get(j));
                ans+=count*count;
            }
        }
        return ans;
    }
}*/
class Solution {
    public int sumCounts(List<Integer> nums) {
        int ans=0;
        for (int i=0;i<nums.size();i++){
            int count=0;
            Set<Integer> set=new HashSet<>();
            for (int j=i;j<nums.size();j++){
                set.add(nums.get(j));
                count=set.size();
                ans+=count*count;
            }
        }
        return ans;
    }
}