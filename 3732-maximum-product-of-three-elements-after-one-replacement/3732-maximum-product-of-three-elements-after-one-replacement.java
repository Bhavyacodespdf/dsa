class Solution {
    public long maxProduct(int[] nums) {
        long max=1;
        long smax=1;

        for(int i=0;i<nums.length;i++){
            if(Math.abs(nums[i])>=max){
                smax=max;
                max=Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>=smax && Math.abs(nums[i])<=max){
                smax=Math.abs(nums[i]);
            }
        }

        if(smax==1 || max==1) return 0;

        return (smax*max)*100000;
    }
}