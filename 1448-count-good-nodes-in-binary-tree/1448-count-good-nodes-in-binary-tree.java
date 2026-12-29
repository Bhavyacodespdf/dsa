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
    public int goodNodes(TreeNode root) {
        int max=root.val;
        int ans=solve(root.left,max)+ solve(root.right,max);
        return ans+1;
    }

    private int solve(TreeNode root,int max){
        if(root==null) return 0;
        int count=0;
        if(root.val>=max){
            max=root.val;
            count++;
        }
        
        return count+solve(root.left,max)+solve(root.right,max);
    }
}