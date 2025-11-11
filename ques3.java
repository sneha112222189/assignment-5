class Solution {
    public int minCostClimbingStairs(int[] nums) {
        int[] dp1 = new int[nums.length];
        int[] dp2 = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            dp1[i]=-1;
            dp2[i]=-1;
        }
        int sum1 = cost(nums,0,dp1);
        int sum2 = cost(nums,1,dp2);
        return Math.min(sum1,sum2);
    }
    int cost(int[] nums,int i,int[] dp){
        if(i>=nums.length) return 0;
    
        if(dp[i]!=-1) return dp[i];
        int sum1 = nums[i] + cost(nums,i+1,dp);
        int sum2 = nums[i] + cost(nums,i+2,dp);
        dp[i] = Math.min(sum1,sum2);
        return dp[i];
    }
}