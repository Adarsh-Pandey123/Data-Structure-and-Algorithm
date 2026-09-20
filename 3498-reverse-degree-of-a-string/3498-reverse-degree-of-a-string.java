class Solution {
    public int reverseDegree(String s) {
        int ans=0;
        for(int i=0;i<s.length();i++){
            int a=s.charAt(i)-97;
            int areverse=26-a;
            ans+=areverse*(i+1);
        }
        return ans;
    }
}