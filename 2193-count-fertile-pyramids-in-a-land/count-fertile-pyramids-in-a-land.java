
class Solution {

    private int countOneDirection(int[][] original) {
        int rows = original.length;
        int cols = original[0].length;

        int[][] dp = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            dp[i] = original[i].clone();
        }

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {

                if (dp[i][j] == 1 && dp[i - 1][j] > 0) {

                    dp[i][j] = Math.min(
                        dp[i - 1][j - 1],
                        dp[i - 1][j + 1]
                    ) + 1;

                    result += dp[i][j] - 1;
                }
            }
        }

        return result;
    }

    public int countPyramids(int[][] grid) {

        int rows = grid.length;

        int result = countOneDirection(grid);

        int[][] reversed = new int[rows][];

        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }

        result += countOneDirection(reversed);

        return result;
    }
}
