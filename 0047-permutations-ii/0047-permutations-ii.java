class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        boolean[] used=new boolean[nums.length];

        solve(0,nums,ans,curr,used);

        return ans;
    }

    private void solve(int i,int[] nums,List<List<Integer>> ans,List<Integer> curr,boolean[] used){
        if(nums.length==curr.size()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int j=0;j<nums.length;j++){
            if(j>0 && nums[j]==nums[j-1] && used[j-1]) continue;
            if(used[j]) continue;
            used[j]=true;
            curr.add(nums[j]);
            solve(j+1,nums,ans,curr,used);
            curr.remove(curr.size()-1);
            used[j]=false;
        }
    }
}