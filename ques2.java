class Solution {
    public int tribonacci(int n) {
        int[] dp = new int[n];
        for(int i=0;i<n;i++){
            dp[i]=-1;
        }
        int sum = number(n,dp);
        return sum;
    }

    int number(int n,int[] dp){
        if(n==0 || n==1) return n;
        if(n==2) return 1;
        while(n>2){
        if(dp[n-1] != -1) return dp[n-1];
        int sum = number(n-1,dp) + number(n-2,dp)+number(n-3,dp);
        dp[n-1] = sum;
        }
        return dp[n-1];
    }
}