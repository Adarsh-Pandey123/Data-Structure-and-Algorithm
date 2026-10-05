class Solution {
    public int scoreOfParentheses(String s) {
        Stack<Integer> t=new Stack<>();
        t.push(0);
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='('){
                t.push(0);
            }
            else{
                int x=t.pop();
                int score=x==0?1:2*x;
                t.push(t.pop()+score);
            }
            i++;
        }
        return t.pop();
    }
}