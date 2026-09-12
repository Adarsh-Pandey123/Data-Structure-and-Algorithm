class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int c=0;
        int j=0;
        int i=0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(i<g.length && j<s.length){
            if(s[j]>=g[i]){
                i++;
                j++;
                c++;
            }else{
                j++;
            }
        }
        return c;
    }
}