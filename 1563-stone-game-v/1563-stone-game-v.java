class Solution {
    int n;
    int dp[][];

    int solve(int[] nums,int[] prefixSum, int start, int end){
        if(start >= end)
            return 0;
        if (dp[start][end] != 0)
            return dp[start][end];
        int score = 0;
        for(int i = start; i <= end-1; i++){
            int leftSum = prefixSum[i] -(start - 1 >= 0 ? prefixSum[start - 1] : 0);
            int rightSum = prefixSum[end] - prefixSum[i];

            if(leftSum < rightSum){
                score =  Math.max(score, solve(nums, prefixSum, start, i) + leftSum);
            }else if(leftSum > rightSum){
                score =  Math.max(score, solve(nums, prefixSum, i+1, end) + rightSum);
            }else{
                score = Math.max(Math.max(score, solve(nums, prefixSum, i+1, end) + rightSum), solve(nums, prefixSum, start, i) + leftSum);
            }
        }
        return dp[start][end] = score;
    }
    public int stoneGameV(int[] stoneValue) {
        n = stoneValue.length;
        int prefixSum[] = new int[n];
        prefixSum[0] = stoneValue[0];
        dp = new int[n+1][n+1];
        for(int i = 1; i < n; i++){
            prefixSum[i] = prefixSum[i-1] + stoneValue[i];
        }
        return solve(stoneValue,prefixSum, 0, n-1);
    }
}