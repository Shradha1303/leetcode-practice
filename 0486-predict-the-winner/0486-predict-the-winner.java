class Solution {

    int solve(int i, int j, int[] nums, int[][] dp) {
        if (i > j)
            return 0;
        if (i == j)
            return nums[i];
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int takei = nums[i] + Math.min(solve(i + 2, j, nums, dp), solve(i + 1, j - 1, nums, dp));
        int takej = nums[j] + Math.min(solve(i + 1, j - 1, nums, dp), solve(i, j - 2, nums, dp));

        return dp[i][j] = Math.max(takei, takej);
    }

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int totalScore = Arrays.stream(nums).reduce(0, (a, b) -> a + b);
        int player1Score = solve(0, nums.length - 1, nums, dp);
        int player2Score = totalScore - player1Score;

        return player1Score >= player2Score;

    }
}