import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int[] bottomRight = { i, j };
                    dfs(land, i, j, bottomRight);
                    groups.add(new int[] { i, j, bottomRight[0], bottomRight[1] });
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }

    private void dfs(int[][] land, int row, int col, int[] bottomRight) {
        land[row][col] = 0;
        bottomRight[0] = Math.max(bottomRight[0], row);
        bottomRight[1] = Math.max(bottomRight[1], col);

        int[] dRow = { -1, 1, 0, 0 };
        int[] dCol = { 0, 0, -1, 1 };

        for (int k = 0; k < 4; k++) {
            int newRow = row + dRow[k];
            int newCol = col + dCol[k];

            if (newRow >= 0 && newRow < land.length && newCol >= 0 && newCol < land[0].length
                    && land[newRow][newCol] == 1) {
                dfs(land, newRow, newCol, bottomRight);
            }
        }
    }
}