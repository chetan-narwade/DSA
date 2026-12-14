class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 1; j < m; j++) {
                grid[i][j] += (grid[i][j] == 0) ? 0 : grid[i][j - 1];
            }
        }

        int result = solve(grid);
        int top = 0;
        int bottom = n - 1;
        while (top < bottom) {
            for (int i = 0; i < m; i++) {
                int temp = grid[top][i];
                grid[top][i] = grid[bottom][i];
                grid[bottom][i] = temp;
            }
            top++;
            bottom--;
        }

        return result + solve(grid);
    }

    public int solve(int grid[][]) {
        int n = grid.length;
        int m = grid[0].length;
        int result = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (grid[i][j] >= 1) {
                    int row = i + 1;
                    int col = j + 1;
                    int cnt = 3;
                    while (row < n && col < m && cnt <= grid[row][col]) {
                        row++;
                        col++;
                        result++;
                        cnt += 2;
                    }
                }
            }
        }

        return result;

    }
}