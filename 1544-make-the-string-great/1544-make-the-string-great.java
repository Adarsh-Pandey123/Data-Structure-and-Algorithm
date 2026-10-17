class Solution {
    public String makeGood(String s) {
        StringBuilder sb=new StringBuilder(s);
        int i=0;
        while(i<sb.length()){
            while(i+1<sb.length() && Math.abs(sb.charAt(i)-sb.charAt(i+1))==32){
                sb.delete(i,i+2);
                i=0;
            }
            i++;
        }
        return sb.toString();

    }
}