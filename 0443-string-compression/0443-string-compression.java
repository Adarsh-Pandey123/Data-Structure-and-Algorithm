class Solution {
    public int compress(char[] chars) {
        StringBuilder ans=new StringBuilder();
        int i=0;
        while(i<chars.length){
            int count=0;
            char ch=chars[i];
            while(i<chars.length && chars[i]==ch){
                count++;
                i++;
            }
            ans.append(ch);

            if(count>1){
                ans.append(count);
            }
        }
        for(int j=0;j<ans.length();j++){
            chars[j]=ans.charAt(j);
        }
        return ans.length();
    }
}