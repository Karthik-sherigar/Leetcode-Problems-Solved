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
    public boolean isPalindrome(ListNode head) {
     
       ListNode current = head;
       ListNode previous = null;
       List<Integer> li = new ArrayList();
       while(current!=null){
        li.add(current.val);
        current = current.next;
       }
       current = head;
       while(current!=null){
        ListNode next = current.next;
        current.next = previous;
        previous = current;
        current = next;
       }
       
       ListNode end = previous;

      for(int i = 0; i<li.size(); i++){
         if(li.get(i)!=end.val){
            return false;
         }
         end = end.next;
      }
       return true;
    }
}