class Solution {
    public int rob(int[] nums) {
        if(nums.length==1)return nums[0];
        int[]dp1=new int[nums.length];
        int[]dp2=new int[nums.length];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int case1=f(nums,0,nums.length-2,dp1);
        int case2=f(nums,1,nums.length-1,dp2);
        return Math.max(case1,case2);
    }
    public int f(int[]nums,int index,int end,int[]dp){
        if(index>end)return 0;

        if(dp[index]!=-1)return dp[index];

        int left=nums[index]+f(nums,index+2,end,dp);
        int right=f(nums,index+1,end,dp);
        return dp[index]=Math.max(right,left);
    }
}