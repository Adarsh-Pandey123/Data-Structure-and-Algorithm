class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            boolean des=false;
            while(!s.isEmpty() && s.peek()>0 && asteroids[i]<0){
            if(s.peek()==Math.abs(asteroids[i])){
                s.pop();
                des=true;
                break;
            }
            if(s.peek()<Math.abs(asteroids[i])){
                s.pop();
            }
            else{
                des=true;
                break;
            }}
            if(!des){
            s.push(asteroids[i]);}
        }
        int i=s.size()-1;
            int[] ans=new int[i+1];
            while(!s.isEmpty()){
                ans[i]=s.pop();
                i--;
            }
        return ans;
    }
}