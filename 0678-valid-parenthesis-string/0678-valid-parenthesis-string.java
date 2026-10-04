class Solution {
    public boolean checkValidString(String s) {
        int open=0;
        int star=0;
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='*'){
                open++;
                star--;
            }
            else if(s.charAt(i)=='('){
                star++;
                open++;
            }
            else if(s.charAt(i)==')'){
                star--;
                open--;
            }
            i++;
            if(open<0){
               return false;
            }
            star = Math.max(0, star);
        }
        return star==0;
    }
}