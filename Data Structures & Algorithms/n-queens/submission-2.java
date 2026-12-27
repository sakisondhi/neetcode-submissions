class Solution {
    List<List<String>> res;
    boolean[] cols;
    boolean[] diag;
    boolean[] antiDiag;

    public void combinations(int row, int n, int[] positions) {
        if (row == n) {
            List<String> board = new ArrayList<>();

            for (int col : positions) {
                char[] line = new char[n];
                Arrays.fill(line, '.');
                line[col] = 'Q';
                board.add(new String(line));
            }

            res.add(board);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (cols[col] || diag[d1] || antiDiag[d2])
                continue;

            // Place queen
            positions[row] = col;
            cols[col] = true;
            diag[d1] = true;
            antiDiag[d2] = true;

            // Explore
            combinations(row + 1, n, positions);

            // Backtrack
            cols[col] = false;
            diag[d1] = false;
            antiDiag[d2] = false;
        }
    }

    public List<List<String>> solveNQueens(int n) {
        res = new ArrayList<>();

        cols = new boolean[n];
        diag = new boolean[2 * n - 1];
        antiDiag = new boolean[2 * n - 1];

        combinations(0, n, new int[n]);

        return res;
    }
}