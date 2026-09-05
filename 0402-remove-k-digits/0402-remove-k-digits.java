class Solution {
    public String removeKdigits(String num, int k) {   Stack<Integer> s=new Stack<>();
        int i=0;
        while (i<num.length()){
            int a=num.charAt(i)-'0';
            while(k>0 && !s.isEmpty() && a<s.peek()){
                s.pop();
                k--;
            }s.push(a);
            i++;
        }
        if(k!=0){
            while (k-->0){
                s.pop();
            }
        }
        StringBuilder ans=new StringBuilder();
        while (!s.isEmpty()){
            ans.append(s.pop());
        }
        if(ans.isEmpty()){
            return "0";
        }
        ans.reverse();
        i=0;
        while(i<ans.length()-1 && ans.charAt(i)=='0'){
            i++;
        }
        return ans.substring(i);
    
    }
}