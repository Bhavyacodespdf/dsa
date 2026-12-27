class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(solve(board,i,j,0,word)) return true;
            }
        }
        return false;
    }

    private boolean solve(char[][] board,int row , int col,int k,String word){
        if(k==word.length()) return true;
        if(row<0 || col<0 || row>=board.length || col>=board[0].length) return false;
        if(board[row][col]!=word.charAt(k)) return false;
        char temp=board[row][col];
        board[row][col]='#'; //for same or false neighbour
        boolean res=solve(board,row+1,col,k+1,word) || solve(board,row,col+1,k+1,word) || solve(board,row-1,col,k+1,word) || solve(board,row,col-1,k+1,word);
        board[row][col]=temp;
        return res;
    }
}