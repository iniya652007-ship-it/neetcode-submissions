

class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Declare what type of datatype you are using
        HashSet<String> h = new HashSet<>();

        // Reads the Sudoku board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {

                char num = board[i][j];

                // If Sudoku has '.', it means empty space
                if (num != '.') {

                    if (!h.add(num + " at the row " + i) ||
                        !h.add(num + " at the column " + j) ||
                        !h.add(num + " at the box " + i / 3 + "-" + j / 3)) {

                        return false;
                    }
                }
            }
        }

        return true;
    }
}

