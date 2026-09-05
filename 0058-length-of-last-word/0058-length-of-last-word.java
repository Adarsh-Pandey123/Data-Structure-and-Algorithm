class Solution {
    public int lengthOfLastWord(String s) {
        String t=s.strip();
        /*int a=0;
        int ans=0;
        while(ans<t.length()){
            if(t.charAt(ans)==' '){
                a=ans;
            }
            ans++;
        }
        if(a==0){
            return t.substring(a).length();
        }
        return t.substring(a+1).length();*/
        String [] aa=t.split(" ");
        return aa[aa.length-1].length();

    }
}