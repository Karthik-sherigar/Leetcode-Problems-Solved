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
    public int maxLevelSum(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque();
        if(root==null){
            return 0;
        }
        q.offer(root);
        int sum = Integer.MIN_VALUE;
        int count = 0;
        int ans = 0;
        while(!q.isEmpty()){
            int l = q.size();
            int s = 0;
            count++;
            for(int i = 0; i<l; i++){
                TreeNode t = q.poll();
                s+=t.val;
                if(t.left!=null){
                    q.offer(t.left);
                }
                if(t.right!=null){
                    q.offer(t.right);
                }
            }
            if(sum<s){
                sum = s;
                ans = count;
            }
        }
        return ans;
    }
}