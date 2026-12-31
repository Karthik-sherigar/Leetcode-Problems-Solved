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
    public int deepestLeavesSum(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque();
        int sum = 0;
        if(root==null){
            return 0;
        }
        q.offer(root);
        while(!q.isEmpty()){
            sum = 0;
            int l = q.size();
            for(int i = 0; i<l; i++){
                TreeNode t = q.poll();
                sum+=t.val;
                if(t.left!=null){
                    q.offer(t.left); 
                }
                if(t.right!=null){
                    q.offer(t.right);
                }
            }
        }
        return sum;
    }
}