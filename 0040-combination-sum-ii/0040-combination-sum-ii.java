class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        int sum=0;

        solve(0,sum,ans,curr,candidates,target);

        return ans;
    }

    private void solve(int i,int sum, List<List<Integer>> ans,List<Integer> curr,int[] candidates, int target){
        if(sum==target){
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(sum>target) return;

        for(int j=i;j<candidates.length;j++){
            if(sum+candidates[j] > target) break;
            if(j>i && candidates[j]==candidates[j-1]) continue;
            sum=sum+candidates[j];
            curr.add(candidates[j]);
            solve(j+1,sum,ans,curr,candidates,target);
            curr.remove(curr.size()-1);
            sum=sum-candidates[j];
        }
    }
}