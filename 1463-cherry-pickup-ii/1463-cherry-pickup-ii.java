class Solution {
    public int cherryPickup(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][][] dp = new int[rows][cols][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < cols; k++) {
                    dp[i][j][k] = Integer.MIN_VALUE;
                }
            }
        }
        dp[0][0][cols - 1] =
            grid[0][0] + grid[0][cols - 1];
        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < cols; k++) {
                    int cherries = grid[i][j];
                    if (j != k) {
                        cherries += grid[i][k];
                    }
                    for (int dj = -1; dj <= 1; dj++) {
                        for (int dk = -1; dk <= 1; dk++) {

                            int prevJ = j + dj;
                            int prevK = k + dk;

                            if (prevJ >= 0 && prevJ < cols &&
                                prevK >= 0 && prevK < cols) {

                                dp[i][j][k] = Math.max(
                                    dp[i][j][k],
                                    dp[i - 1][prevJ][prevK] + cherries
                                );
                            }
                        }
                    }
                }
            }
        }
        int ans = 0;
        for (int j = 0; j < cols; j++) {
            for (int k = 0; k < cols; k++) {
                ans = Math.max(ans, dp[rows - 1][j][k]);
            }
        }
        return ans;
    }
}
