class Solution {
    public int maximalSquare(char[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;
        int[][] dp = new int[r][c];
        int max = 0;

        for (int i = 0; i < r; i++) {
            dp[i][0] = matrix[i][0] - '0';
            max = Math.max(dp[i][0], max);
        }

        for (int j = 0; j < c; j++) {
            dp[0][j] = matrix[0][j] - '0';
            max = Math.max(dp[0][j], max);
        }

        for (int i = 1; i < r; i++) {
            for (int j = 1; j < c; j++) {
                int cur = matrix[i][j] - '0';
                if (cur == 1) {
                    int top = dp[i - 1][j];
                    int left = dp[i][j - 1];
                    int dia = dp[i - 1][j - 1];
                    
                    dp[i][j] = Math.min(Math.min(top, left), dia) + 1;
                    max = Math.max(dp[i][j], max);
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return max * max;
    }
}
