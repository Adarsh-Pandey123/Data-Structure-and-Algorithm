class Solution {
    public String reverseParentheses(String s) {
        Stack<String> temp=new Stack<>();
        StringBuilder a=new StringBuilder();
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='('){
                temp.push(a.toString());
                a=new StringBuilder();
                i++;
            }
            else if (s.charAt(i)==')'){
                StringBuilder rev=new StringBuilder(a).reverse();
                a=new StringBuilder(temp.pop()+rev);
                i++;
            }
            else{
                a.append(s.charAt(i));
                i++;
            }
        }
        return a.toString();
    }
}