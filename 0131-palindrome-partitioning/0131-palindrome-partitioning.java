class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String> curr=new ArrayList<>();

        solve(0,s,ans,curr);

        return ans;
    }

    private void solve(int i,String s,List<List<String>> ans,List<String> curr){
        if(i==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int j=i;j<s.length();j++){
            boolean res=isPalindrome(s,i,j);
            if(res){
                curr.add(s.substring(i,j+1));
                solve(j+1,s,ans,curr);
                curr.remove(curr.size()-1);
            }
        }
    }

    private boolean isPalindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}