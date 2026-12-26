class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

        solve(1,n,k,ans,curr);
        return ans;
    }

    private void solve(int i,int n,int k,List<List<Integer>> ans,List<Integer> curr){
        if(curr.size()==k){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int j=i;j<=n;j++){
            curr.add(j);
            solve(j+1,n,k,ans,curr);
            curr.remove(curr.size()-1);
        }
    }
}