class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        solve(0,nums,curr,ans);
        return ans;
    }

    private void solve(int n,int[] nums ,List<Integer> curr,List<List<Integer>> ans){
        if(n==nums.length){
            ans.add(new ArrayList(curr));
            return;
        }

        curr.add(nums[n]);
        solve(n+1,nums,curr,ans);

        curr.remove(curr.size()-1);
        solve(n+1,nums,curr,ans);
    }
}