/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
       List<ListNode> al = new ArrayList();
       ListNode temp = head;
       while(temp!=null){
            if(al.contains(temp)){
                return true;
            }
            al.add(temp);

            temp = temp.next;
       }
       return false;
    }
}