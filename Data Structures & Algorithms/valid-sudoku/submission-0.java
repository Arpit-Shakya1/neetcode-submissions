
class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                char num = board[i][j];

                // Empty cell ko ignore karo
                if (num == '.') {
                    continue;
                }

                // Row, Column aur Box ke liye keys
                String row = num + " in row " + i;
                String col = num + " in col " + j;

                String box = num + " in box "
                        + (i / 3) + "-" + (j / 3);

                // Duplicate check
                if (set.contains(row) ||
                    set.contains(col) ||
                    set.contains(box)) {
                    return false;
                }

                // Store all three keys
                set.add(row);
                set.add(col);
                set.add(box);
            }
        }

        return true;
    }
}
