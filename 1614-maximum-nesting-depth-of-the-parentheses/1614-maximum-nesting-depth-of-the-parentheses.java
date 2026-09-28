class Solution {
    public int maxDepth(String s) {
        Stack<Character> temp=new Stack<>();
        int max=0;
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='('){
                temp.push(s.charAt(i));
                i++;
            }
            else if(s.charAt(i)==')'){
                temp.pop();
                i++;
            }
            else{
                i++;
            }
            max=Math.max(max,temp.size());
        }
        return max;

    }
}