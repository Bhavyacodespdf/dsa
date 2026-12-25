class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans=new ArrayList<>();
        StringBuilder curr=new StringBuilder(s);

        solve(0,s,ans,curr);
        return ans;
    }

    private void solve(int i,String s,List<String> ans,StringBuilder curr){
        if(i==s.length()){
            ans.add(curr.toString());
            return;
        }

        solve(i+1,s,ans,curr);
        if(Character.isLowerCase(curr.charAt(i))){
            curr.setCharAt(i, Character.toUpperCase(curr.charAt(i)));
            solve(i+1,s,ans,curr);
            curr.setCharAt(i, Character.toLowerCase(curr.charAt(i)));
        }

        if(Character.isUpperCase(curr.charAt(i))){
            curr.setCharAt(i, Character.toLowerCase(curr.charAt(i)));
            solve(i+1,s,ans,curr);
            curr.setCharAt(i, Character.toUpperCase(curr.charAt(i)));
        }

    }
}