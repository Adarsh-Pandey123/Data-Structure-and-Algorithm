class Solution {
    public int romanToInt(String s) {
        int ans=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='M'){
                ans+=1000;
            }
            else if(s.charAt(i)=='D'){
                ans+=500;
            }
            else if(s.charAt(i)=='C'){
                if(i+1<s.length() && s.charAt(i+1)=='D'){
                    ans+=(500-100);
                    i++;
                }
                else if(i+1<s.length() && s.charAt(i+1)=='M'){
                    ans+=(1000-100);
                    i++;
                }else{
                    ans+=100;
                }
            }
            else if(s.charAt(i)=='L'){
                ans+=50;
            }
            else if(s.charAt(i)=='X'){
                if(i+1<s.length() && s.charAt(i+1)=='L'){
                    ans+=(50-10);
                    i++;
                }
                else if(i+1<s.length() && s.charAt(i+1)=='C'){
                    ans+=(100-10);
                    i++;
                }else{
                    ans+=10;
                }
            }
            else if(s.charAt(i)=='V'){
                ans+=5;
            }
            else if(s.charAt(i)=='I'){
                if(i+1<s.length() && s.charAt(i+1)=='V'){
                    ans+=(5-1);
                    i++;
                }
                else if(i+1<s.length() && s.charAt(i+1)=='X'){
                    ans+=(10-1);
                    i++;
                }else{
                    ans+=1;
                }
            }
        }
        return ans;
    }
}