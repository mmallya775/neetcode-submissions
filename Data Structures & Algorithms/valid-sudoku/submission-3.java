class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> boxes = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            boxes.add(new HashSet<>());
        }

        for (int i = 0; i < 9; i++) {
            Set<Character> horizontals = new HashSet<>();
            Set<Character> verticals = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                int box = (i / 3) * 3 + j / 3;
                char rowCell = board[i][j];
                char colCell = board[j][i];

                if (rowCell != '.' && (!horizontals.add(rowCell) || !boxes.get(box).add(rowCell)))
                    return false;

                if (colCell != '.' && !verticals.add(colCell))
                    return false;
            }
        }
        return true;
    }
}
