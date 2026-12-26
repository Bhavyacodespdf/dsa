class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        int sum=0;

        solve(1,sum,ans,curr,k,n);

        return ans;
    }

    private void solve(int i,int sum,List<List<Integer>> ans,List<Integer> curr,int k, int n){
        if(sum==n && curr.size()==k){
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(sum>n) return;

        for(int j=i;j<=9;j++){
            if(sum+j > n || curr.size()>n) break;
            sum+=j;
            curr.add(j);
            solve(j+1,sum,ans,curr,k,n);
            curr.remove(curr.size()-1);
            sum-=j;
        }

    }
}