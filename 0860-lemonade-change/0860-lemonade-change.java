class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0;
        int ten=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                five++;}
            else if(five>0 && bills[i]==10){
                ten++;
                five--;
            }else if((five>2 || (ten>0 && five>0)) && bills[i]==20){
                if(ten>0 && five>0){
                ten--;
                five--;
                }else{
                    five-=3;
                }
            }
            else{return false;}
            
        } 
        return true;
    }
}