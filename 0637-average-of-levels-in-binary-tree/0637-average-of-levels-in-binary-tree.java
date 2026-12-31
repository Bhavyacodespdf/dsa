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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            double avg=0.0;
            double occ=0.0;
            for(int i=0;i<size;i++){
                TreeNode n=q.poll();
                avg+=n.val;
                occ++;
                if(n.left!=null) q.add(n.left);
                if(n.right!=null) q.add(n.right);
            }

            avg=avg/occ;
            ans.add(avg);
        }

        return ans;
    }
}