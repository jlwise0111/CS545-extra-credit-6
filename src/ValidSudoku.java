/**
 * LeetCode medium: https://leetcode.com/problems/valid-sudoku
 */
public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int num = board[i][j] - '0';
                int index = num - 1;
                int boxIndex = (i / 3) * 3 + (j / 3);

                if (rows[i][index] || cols[j][index] || boxes[boxIndex][index]) {
                    return false;
                }

                rows[i][index] = cols[j][index] = boxes[boxIndex][index] = true;
            }
        }

        return true;
    }
}
