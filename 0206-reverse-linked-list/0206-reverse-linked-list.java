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
        // Base case
        if (head == null || head.next == null) {
            return head;
        }
        // Reverse the remaining linked list
        ListNode newHead = reverseList(head.next);

        // Reverse the current connection
        head.next.next = head;

        // Remove the old forward connection
        head.next = null;

        return newHead;
    }
}