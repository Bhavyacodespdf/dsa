class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        StringBuilder curr=new StringBuilder();

        String[] map = {
            "",
            "",
            "abc",
            "def",
            "ghi",
            "jkl",
            "mno",
            "pqrs",
            "tuv",
            "wxyz"
        };

        solve(0,digits,curr,ans,map);
        return ans;

    }

    private void solve(int i,String digits,StringBuilder curr,List<String> ans,String[] map){
        if(i==digits.length()){
            ans.add(curr.toString());
            return;
        }

        int digit=digits.charAt(i)-'0';
        String letter=map[digit];

        for(char c : letter.toCharArray()){
            curr.append(c);
            solve(i+1,digits,curr,ans,map);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}