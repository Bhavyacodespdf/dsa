/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int minDepth(TreeNode root) {
        int ans=solve(root);
        return ans;
    }

    private int solve(TreeNode root){
        if(root==null) return 0;

        int L=solve(root.left);
        int R=solve(root.right);
        
        if(L==0) return R+1;
        if(R==0) return L+1;

        return Math.min(L,R)+1;
    }
}