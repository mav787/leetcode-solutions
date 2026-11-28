package Z2025.T100_999;

import java.util.*;

public class T419 {
    class Solution {
        public int countBattleships(char[][] board) {
            int res = 0;
            for(int i = 0; i < board.length; i++){
                for(int j = 0; j < board[0].length; j++){
                    if(board[i][j] == 'X'){
                        res++;
                        clear(board, i, j);
                    }
                }
            }

            return res;
        }

        private void clear(char[][] board, int i, int j){
            if(i < 0 || i >= board.length || j < 0 || j >= board[i].length){
                return;
            }
            if(board[i][j] == '.'){
                return;
            }

            board[i][j] = '.';
            clear(board, i - 1, j);
            clear(board, i + 1, j);
            clear(board, i, j - 1);
            clear(board, i, j + 1);
        }
    }

}
