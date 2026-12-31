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
    class Pair {
    TreeNode node;
    int index;
    Pair(TreeNode node,int index){
        this.node=node;
        this.index=index;
    }
}
    public int widthOfBinaryTree(TreeNode root) {
        int width=0;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(root,0));
        while(!q.isEmpty()){
            int size=q.size();
            int min=q.peek().index;
            int first=0;
            int last=0;
            for(int i=0;i<size;i++){
                Pair p=q.poll();
                int pos=p.index-min; //prevent overflow
                if(i==0) first=pos;
                if(i==size-1) last=pos;
                if(p.node.left!=null) q.add(new Pair(p.node.left,2*pos+1));
                if(p.node.right!=null) q.add(new Pair(p.node.right,2*pos+2));
            }

            width=Math.max(width,last-first+1);
        }

        return width;
    }
}