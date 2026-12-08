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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        List<Integer> li = new ArrayList();
        ListNode current = list1;
        while(current!=null){
            li.add(current.val);
            current = current.next;
        }
        ListNode current2 = list2;
        while(current2!=null){
            li.add(current2.val);
            current2 = current2.next;
        }
        Collections.sort(li);
        ListNode newList = null;
        ListNode c = newList;
        int i = 0;
        while(i<li.size()){
            if(newList==null){
                newList = new ListNode(li.get(i));
                i++;
                c = newList;
            }else{
                c.next = new ListNode(li.get(i));
                i++;
                c = c.next;
            }
        }
        return newList;
    }
}