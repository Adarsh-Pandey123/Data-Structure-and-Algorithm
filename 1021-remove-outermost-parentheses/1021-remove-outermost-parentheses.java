class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sa=new StringBuilder();
        char[] w=s.toCharArray();
        int count=0;
        int l=0;
        for (int i = 0; i < w.length; i++) {
            if (w[i]=='('){
                count++;
            }
            if (w[i]==')'){
                count--;
            }
            if (count==0){
                sa.append(w,l+1,i-l-1);
                l=i+1;
            }
        }
        return sa.toString();
    }
}