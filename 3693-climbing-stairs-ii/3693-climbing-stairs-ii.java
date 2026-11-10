class Solution {
    int minCostJump(int idx, int n, int[] costs, int[] dp) {
        if (idx == n + 1) {
            return 0;
        }
        if(dp[idx] != -1){
            return dp[idx];
        }
        int step_1 = Integer.MAX_VALUE;
        int step_2 = Integer.MAX_VALUE;
        int step_3 = Integer.MAX_VALUE;
        int i = idx - 1;
        step_1 = costs[i] + 1 * 1 + minCostJump(idx + 1, n, costs, dp);
        if (idx + 1 <= n)
            step_2 = costs[i + 1] + 2 * 2 + minCostJump(idx + 2, n, costs, dp);
        if (idx + 2 <= n)
            step_3 = costs[i + 2] + 3 * 3 + minCostJump(idx + 3, n, costs, dp);

        return dp[idx] = Math.min(step_1, Math.min(step_2, step_3));
    }

    public int climbStairs(int n, int[] costs) {
        int dp[] = new int[n+2];
        Arrays.fill(dp, -1);
        int minCost = minCostJump(1, n, costs, dp);
        return minCost;
    }
}