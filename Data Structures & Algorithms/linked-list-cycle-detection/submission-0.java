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
    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> h = new HashSet<>();
         ListNode current=head;
         while(current!=null) {
         if(h.contains(current)) {
            return true;
         }
         h.add(current);
      current = current.next;
         }
    return false;
         }
        
    }

