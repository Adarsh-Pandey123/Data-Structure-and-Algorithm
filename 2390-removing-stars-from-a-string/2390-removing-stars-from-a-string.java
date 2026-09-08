class Solution {
    public String removeStars(String s) {
        Stack<Character> ans=new Stack<>();
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)=='*'){
                ans.pop();
            }
            else{ans.push(s.charAt(i));}
        }
        StringBuilder su=new StringBuilder();
        while (!ans.isEmpty()){
            su.append(ans.pop());
        }
        return su.reverse().toString();
        }
}