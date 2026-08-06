class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    static boolean solve(char[][] board){
        int n= board.length;
        int row=-1;
        int col=-1;
        boolean emptyleft=true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j]=='.'){
                    row=i;
                    col=j;
                    emptyleft=false;
                    break;
                }
            }
            if (emptyleft==false){
                break;
            }
        }
        if (emptyleft==true){
            return true;
        }

        //backtrack
        for (int i = 1; i <=9; i++) {
            char ch=(char)(i+'0');
            if (isSafe(board,row,col,ch)){
                board[row][col]= ch;
                if (solve(board)) {
                    return true;
                }else {
                    board[row][col]='.';
                }
            }

        }
        return false;
    }


    static boolean isSafe(char[][] board, int r, int c, char num){
        //row and col
        for (int i = 0; i < board.length; i++) {
            if (board[r][i]==num){
                return false;
            }
            if(board[i][c]==num){
                return false;
            }
        }
        //3*3 box
        int sq=(int)Math.sqrt(board.length);
        int rows=r-r%sq;
        int cols=c-c%sq;
        for (int ro = rows; ro <rows+sq; ro++) {
            for (int co = cols; co <cols+sq ; co++) {
                if (board[ro][co]==num){
                    return false;
                }
            }
        }
        return true;
    }
}