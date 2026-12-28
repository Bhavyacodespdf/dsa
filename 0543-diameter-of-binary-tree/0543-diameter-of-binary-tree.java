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
    private int best = 0; 
    public int diameterOfBinaryTree(TreeNode root) {
        int ans=solve(root);
        return best;
    }

    private int solve(TreeNode root){
        if(root==null) return 0;

        int L=solve(root.left);
        int R=solve(root.right);

        best= Math.max(best,L+R);

        return (L>=R) ? L+1 : R+1;
    }
}