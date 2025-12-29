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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(n == 1 && head.next == null) return head = head.next;
        ListNode temp = head;
        while(temp != null){
            if(n == 1){
                break;
            }
            temp = temp.next;
            n--;
        }
        ListNode deleteNode = head;
        ListNode prev = null;
        while(temp.next != null){
            prev = deleteNode;
            deleteNode = deleteNode.next;
            temp = temp.next;
        }
        if(prev == null){
            return head = head.next;
        }
        prev.next = deleteNode.next;
        deleteNode.next = null;
        return head;

    }
}