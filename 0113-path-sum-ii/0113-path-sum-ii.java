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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        int sum=0;
        solve(root,targetSum,ans,curr,sum);
        return ans;
    }

    private void solve(TreeNode root,int targetSum,List<List<Integer>> ans,List<Integer> curr,int sum){
        if(root==null) return;
        sum+=root.val;
        curr.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum) ans.add(new ArrayList<>(curr));
        }
        
        solve(root.left,targetSum,ans,curr,sum);
        solve(root.right,targetSum,ans,curr,sum);
        curr.remove(curr.size()-1);
    }

    
}