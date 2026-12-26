class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        int ans=solve(0,sum,nums,target);

        return ans;
    }

    private int solve(int i,int sum,int[] nums,int target){
        if(i==nums.length){
            if(sum==target){
                return 1;
            }
            return 0;
        }

        int pick=solve(i+1,sum+nums[i],nums,target);
        int notpick=solve(i+1,sum-nums[i],nums,target);

        return pick+notpick;
    }
}