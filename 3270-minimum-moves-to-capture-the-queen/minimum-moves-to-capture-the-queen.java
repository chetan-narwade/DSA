
class Solution {
    public int minMovesToCaptureTheQueen(int a, int b, int c, int d, int e, int f) {
        int[][] grid = new int[9][9];

        grid[a][b] = 1; 
        grid[c][d] = 2; 
        grid[e][f] = 3; 

        if (solve(c, d, grid) || f(a, b, grid)) {
            return 1;
        }

        return 2;
    }

    public boolean solve(int row, int col, int[][] grid) {

        int[][] dir = {
            {1, 1}, {-1, -1},
            {1, -1}, {-1, 1}
        };

        for (int[] d : dir) {
            int r = row + d[0];
            int c = col + d[1];

            while (r >= 1 && r <= 8 && c >= 1 && c <= 8) {

                if (grid[r][c] == 3) return true;

                if (grid[r][c] != 0) break;

                r += d[0];
                c += d[1];
            }
        }

        return false;
    }

    public boolean f(int row, int col, int[][] grid) {

        int[][] dir = {
            {1, 0}, {-1, 0},
            {0, 1}, {0, -1}
        };

        for (int[] d : dir) {
            int r = row + d[0];
            int c = col + d[1];

            while (r >= 1 && r <= 8 && c >= 1 && c <= 8) {

                if (grid[r][c] == 3) return true;

                if (grid[r][c] != 0) break;

                r += d[0];
                c += d[1];
            }
        }

        return false;
    }
}
