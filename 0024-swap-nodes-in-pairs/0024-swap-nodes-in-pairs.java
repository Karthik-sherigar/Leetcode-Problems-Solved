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
    public ListNode swapPairs(ListNode head) {
        ListNode d = new ListNode(0);
        d.next = head;
        ListNode current = d;
        while(current.next!=null && current.next.next!=null){
            ListNode node1 = current.next;
            ListNode node2 = node1.next;

            node1.next = node2.next;
            node2.next = node1;

            current.next = node2;
            current = node1;
        }
        return d.next;
    }
}