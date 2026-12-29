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
    public int maxans = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        int ans=solve(root);

        return maxans;
    }

    private int solve(TreeNode root){
        if(root==null) return 0;

        int l=solve(root.left);
        int r=solve(root.right);

        int one_best=Math.max(l,r) + root.val;

        int root_best=root.val;

        int both_best=l+r+root.val;

        maxans=Math.max(Math.max(maxans,one_best),Math.max(root_best,both_best));

        return Math.max(root_best,one_best);

    }
}