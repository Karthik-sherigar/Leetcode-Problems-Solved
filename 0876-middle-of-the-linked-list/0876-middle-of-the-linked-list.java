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
    public ListNode middleNode(ListNode head) {
        List<Integer> al = new ArrayList();
        ListNode current = head;
        int c = 0;
        while(current!=null){
            c++;
            current = current.next;
        }
        int middle = c/2;
        current = head;
        while(middle!=0){
            current = current.next;
            middle--;
        }
        return current;
    }
}