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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque();
        List<List<Integer>> res = new ArrayList();
        if(root==null){
            return res;
        }
        q.offer(root);
        int count = 0;
        while(!q.isEmpty()){
            List<Integer> list = new ArrayList();
            int l = q.size();
            for(int i = 0; i<l; i++){
                TreeNode t = q.poll();
                list.add(t.val);
                if(t.left!=null){
                    q.offer(t.left);
                }
                if(t.right!=null){
                    q.offer(t.right);
                }
            }
            if(count%2!=0){
                Collections.reverse(list);
                res.add(list);
            }else{
                res.add(list);
            }
            count++;

        }
        return res;
    }
}