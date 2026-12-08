/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        List<Integer> al = new ArrayList();
        ListNode current = head;
        while(current!=null){
            al.add(current.val);
            current = current.next;
        }
        current = head;
        int i = al.size()-1;
        while(current!=null){
            current.val = al.get(i);
            i--;
            current = current.next;
        }
        return head;
    }
}