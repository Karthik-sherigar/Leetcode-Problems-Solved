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
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> list = new ArrayList();
        Deque<TreeNode> q = new ArrayDeque();
        if(root==null){
            return list;
        }

        q.offer(root);
        
        while(!q.isEmpty()){
            int max = Integer.MIN_VALUE;
            int l = q.size();
            for(int i = 0; i<l; i++){
                TreeNode t = q.poll();
                max = Math.max(max, t.val);
                if(t.left!=null){
                    q.offer(t.left);
                }
                if(t.right!=null){
                    q.offer(t.right);
                }
            }
            list.add(max);
        }
        return list;
    }
}