class Solution {
    public ListNode middleNode(ListNode head) {
        int c = 0;
        ListNode curr = head;
        while (curr != null) {
            c++;
            curr = curr.next;
        }
        int mid = (c / 2) + 1;
        curr = head;
        c = 1;
        while (curr != null) {
            if (c == mid) {
                return curr;
            }
            curr = curr.next;
            c++;
        }
        return head;
    }
}