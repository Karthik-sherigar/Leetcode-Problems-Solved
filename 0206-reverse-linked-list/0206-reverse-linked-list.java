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
        Collections.reverse(al);
        ListNode head1 = head;
        for(int i = 0; i<al.size(); i++){
            head1.val = al.get(i);
            head1=head1.next;
        }
        return head;
    }
}