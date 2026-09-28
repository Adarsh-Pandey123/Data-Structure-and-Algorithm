class Solution {
    public int maxDepth(String s) {
        Stack<Character> temp=new Stack<>();
        int max=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                temp.push(s.charAt(i));
                max=Math.max(max,temp.size());
            }
            else if(s.charAt(i)==')'){
                temp.pop();
            }
        }
        return max;

    }
}