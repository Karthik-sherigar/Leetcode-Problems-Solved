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
    public ListNode deleteDuplicates(ListNode head) {
        List<ListNode>li = new ArrayList();
        ListNode current = head;
        
        while(current!=null){
            ListNode t = head;
            int count = 0;
            while(t!=null){
                if(t.val==current.val){count++;}
                t = t.next;
            }
            if(count==1){
                li.add(current);
            }
            current=current.next;
        }
        if(li.isEmpty()){
            return null;
        }
        ListNode temp = li.get(0);
        ListNode cur = temp;
        for(int i = 1; i<li.size(); i++){
            cur.next = li.get(i);
            cur = cur.next;
        }
        cur.next = null;
        return temp;
    }
}