class Solution {
    public int rob(int[] nums) {
        int[]dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return f(0,nums,dp);
    }
    public int f(int index,int[]nums,int[]dp){
        if(index>=nums.length){
            return 0;
        }
        if(dp[index]!=-1)return dp[index];
        int left=Integer.MIN_VALUE;
        int right=Integer.MIN_VALUE;
        left=nums[index]+f(index+2,nums,dp);
        right=f(index+1,nums,dp);
        return dp[index]=Math.max(left,right);
    }
}