class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        StringBuilder curr=new StringBuilder();
        int open=0,close=0;
        solve(n,open,close,ans,curr);
        return ans;
    }

    private void solve(int n,int open,int close,List<String> ans,StringBuilder curr){
        if((open==n && close==n)){
            ans.add(curr.toString());
            return;
        }
        

        if(open<n){
            curr.append("(");
            solve(n,open+1,close,ans,curr);
            curr.deleteCharAt(curr.length()-1);
        }

        if(close<n && (open>close)){
            curr.append(")");
            solve(n,open,close+1,ans,curr);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}