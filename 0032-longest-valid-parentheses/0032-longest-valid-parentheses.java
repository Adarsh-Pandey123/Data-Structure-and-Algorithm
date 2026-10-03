class Solution {
    public int longestValidParentheses(String s) {
        /*int max=0;
        for(int i=0;i<s.length();i++){
            Stack<Character> ans=new Stack<>();
            int len=0;
            for (int j=i;j<s.length();j++){
                if(s.charAt(j)=='('){
                    ans.push(s.charAt(j));
                    len++;
                }
                else{
                    if(ans.isEmpty()){
                        break;
                    }
                    ans.pop();
                    len++;
                    
                }
                if(ans.isEmpty()){
                    max=Math.max(max,len);
                }
            }
        }
        return max;*/
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            }
            else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                }
                else {
                    max = Math.max(max, i - stack.peek());
                }
            }
        }

        return max;
    }
}