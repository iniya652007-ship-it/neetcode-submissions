
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode Node = new ListNode(0);
        ListNode newNode = Node;

        while (list1 != null && list2 != null) {

            if (list1.val < list2.val) {
                Node.next = list1;
                list1 = list1.next;
            } else {
                Node.next = list2;
                list2 = list2.next;
            }

            Node = Node.next;
        }

        if (list1 != null)
            Node.next = list1;
        else
            Node.next = list2;

        return newNode.next;
    }
}
