class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        if(s.length()==0){
            return 0;
        }
        int i=0;
        int n=1;
        if (s.charAt(i)=='-'){
            n=-1;
            i++;
        }else if (s.charAt(i)=='+'){
            i++;
        }
        long sum=0;
        while(i<s.length() && s.charAt(i) >= '0' &&  s.charAt(i) <= '9'){
            sum=sum*10+(s.charAt(i)-'0');
            if(n==-1 && -sum<Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            if(n==1 && sum>Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            i++;

        }
        return (int)(n*sum);
    }
}