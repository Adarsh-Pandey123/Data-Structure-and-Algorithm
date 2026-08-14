class Solution {
    public List<String> generateParenthesis(int n) {
        return gp("",0,0,n,new ArrayList<>());
    }
        
    static List<String> gp(String p,int s,int f, int n,List<String> a){
        if (s==n && f==n){
            a.add(p);
        }
        if (s<n){
            gp(p+"(",s+1,f,n,a);
        }
        if (f<s){
            gp(p+")",s,f+1,n,a);
        }
        return a;
    }
}