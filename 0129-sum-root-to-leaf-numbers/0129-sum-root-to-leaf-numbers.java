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
    private int bestSum=0;
    public int sumNumbers(TreeNode root) {
        int sum=solve(root,0);
        return sum;
    }

    private int solve(TreeNode root,int esum){
        if(root==null) return 0;
        esum=(esum*10)+root.val;
        if(root.left==null && root.right==null) return esum;

        return solve(root.left,esum) + solve(root.right,esum);
    }
}