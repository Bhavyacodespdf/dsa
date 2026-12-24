class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1; 
        return check(s,left,right);
    }

    private boolean check(String s ,int left ,int right){
        if(left>right) return true;
        char c1=s.charAt(left);
        char c2=s.charAt(right);
        if(!Character.isLetterOrDigit(c1)) return check(s,left+1,right);
        if(!Character.isLetterOrDigit(c2)) return check(s,left,right-1);
        if (Character.toLowerCase(c1)==Character.toLowerCase(c2)) return check(s,left+1,right-1);
        else return false;
    }
}