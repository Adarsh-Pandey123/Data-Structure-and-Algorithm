class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(found(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean found(char[][] board,String word,int r,int c,int i){
        if (i==word.length()){
            return true;
        }
        if (r<0 || r>=board.length || c<0 || c>=board[0].length ){
            return false;
        }
        if (board[r][c]!=word.charAt(i)){
            return false;
        }
        
        char temp=board[r][c];
        board[r][c]='@';
        
        boolean ans=found(board,word,r-1,c,i+1)||
                found(board,word,r+1,c,i+1)||
                found(board,word,r,c-1,i+1)||
                found(board,word,r,c+1,i+1);
        board[r][c]=temp;
        
        return ans;
    }
}