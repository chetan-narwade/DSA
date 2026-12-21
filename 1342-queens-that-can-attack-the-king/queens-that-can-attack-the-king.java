
class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {

        int grid[][] = new int[8][8];

        List<List<Integer>> result = new ArrayList<>();

        for (int[] queen : queens) {
            grid[queen[0]][queen[1]] = 1;
        }

        int row = king[0];
        int col = king[1];

        // Down
        for (int i = row + 1; i < 8; i++) {
            if (grid[i][col] == 1) {
                result.add(Arrays.asList(i, col));
                break;
            }
        }

        // Up
        for (int i = row - 1; i >= 0; i--) {
            if (grid[i][col] == 1) {
                result.add(Arrays.asList(i, col));
                break;
            }
        }

        // Right
        for (int i = col + 1; i < 8; i++) {
            if (grid[row][i] == 1) {
                result.add(Arrays.asList(row, i));
                break;
            }
        }

        // Left
        for (int i = col - 1; i >= 0; i--) {
            if (grid[row][i] == 1) {
                result.add(Arrays.asList(row, i));
                break;
            }
        }

        // Down Right
        for (int i = 1; row + i < 8 && col + i < 8; i++) {
            if (grid[row + i][col + i] == 1) {
                result.add(Arrays.asList(row + i, col + i));
                break;
            }
        }

        // Down Left
        for (int i = 1; row + i < 8 && col - i >= 0; i++) {
            if (grid[row + i][col - i] == 1) {
                result.add(Arrays.asList(row + i, col - i));
                break;
            }
        }

        // Up Right
        for (int i = 1; row - i >= 0 && col + i < 8; i++) {
            if (grid[row - i][col + i] == 1) {
                result.add(Arrays.asList(row - i, col + i));
                break;
            }
        }

        // Up Left
        for (int i = 1; row - i >= 0 && col - i >= 0; i++) {
            if (grid[row - i][col - i] == 1) {
                result.add(Arrays.asList(row - i, col - i));
                break;
            }
        }

        return result;
    }
}
