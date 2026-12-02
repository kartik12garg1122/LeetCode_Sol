class Solution {
    public int climbStairs(int n) {
        int count=0;
        int[]dp=new int[n+1];
        return f(n,dp);
    }
    public int f(int n,int[]dp){
        if(n==0)return 1;
        if(n==1)return 1;
        if(dp[n]!=0)return dp[n];
        int left=f(n-1,dp);
        int right=f(n-2,dp);
        return dp[n]=left+right;
    }
}