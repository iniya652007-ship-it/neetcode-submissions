class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<String> h = new HashSet<>();

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                char num = board[i][j];

                if (num != '.') {

                    if (!h.add(num + " at row " + i) ||
                        !h.add(num + " at column " + j) ||
                        !h.add(num + " at box " + i/3 + "-" + j/3)) {

                        return false;
                    }
                }
            }
        }

        return true;
    }
}
