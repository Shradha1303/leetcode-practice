class Solution {
    int n;
    int dp[];

    int solve(int i, int[] stoneValues){
        if(i >= n)
            return 0;
        if(dp[i] != -1)
            return dp[i];
        int result = Integer.MIN_VALUE;
        result = Math.max(result, stoneValues[i] - solve(i + 1, stoneValues));
        if(i + 1 < n) 
            result = Math.max(result, stoneValues[i] + stoneValues[i+1] - solve(i + 2, stoneValues));
        if(i + 2 < n) 
            result = Math.max(result, stoneValues[i] + stoneValues[i+1] + stoneValues[i+2] - solve(i + 3, stoneValues));
        return dp[i] = result;
    }

    public String stoneGameIII(int[] stoneValue) {
        n = stoneValue.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        int result = solve(0, stoneValue);
        if(result > 0)
            return "Alice";
        else if(result < 0)
            return "Bob";
        else 
            return "Tie";
    }
}