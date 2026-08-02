class Solution {
    int n;
    int dp[][] = new int[501][501];

    int solve(int i, int j, int[] piles){
        if(i > j) 
            return 0;
        if(i == j)
            return piles[i];
        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int takeStart = piles[i] + Math.min(solve(i+2, j, piles), solve(i+1, j-1,piles));
        int takeEnd = piles[j] + Math.min(solve(i+1, j -1, piles), solve(i, j-2, piles));

        return dp[i][j] = Math.max(takeStart, takeEnd);
    }
    public boolean stoneGame(int[] piles) {
        n = piles.length;
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        int totalSum = Arrays.stream(piles).sum();
        int aliceScore = solve(0, n - 1, piles); 
        int bobScore = totalSum - aliceScore;

        return aliceScore > bobScore;
    }
}