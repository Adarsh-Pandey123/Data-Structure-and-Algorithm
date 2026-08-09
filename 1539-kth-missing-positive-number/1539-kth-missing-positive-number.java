class Solution {
    public int findKthPositive(int[] arr, int k) {
        List<Integer> ans= new ArrayList<>();
        int i=0;
        int t=1;
        while(i<arr.length){
            if(t!=arr[i]){
                ans.add(t);
                t++;
            }
            else{
                t++;
                i++;
            }
        }
        if (k<=ans.size()){
            return ans.get(k-1);}
        else {
            return arr[arr.length-1]+k-ans.size();
        }
    }
}