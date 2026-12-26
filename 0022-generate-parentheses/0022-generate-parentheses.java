class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        StringBuilder curr=new StringBuilder();
        int open=0,close=0;

        solve(n,open,close,curr,ans);

        return ans;
    }

    private void solve(int n,int open,int close,StringBuilder curr,List<String> ans){
        if(open==n && close==n){
            ans.add(curr.toString());
            return;
        }

        if(open<n){
            curr.append('(');
            solve(n,open+1,close,curr,ans);
            curr.deleteCharAt(curr.length()-1);
        }

        if(close<n && open>close){
            curr.append(')');
            solve(n,open,close+1,curr,ans);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}