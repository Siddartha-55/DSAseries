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
        if(head.next == null) return true;
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = reverseLL(slow.next);
        ListNode temp = newHead;
        slow = head;
        while(temp != null){
            if(slow.val != temp.val){
                reverseLL(newHead);
                return false;
            }
            slow = slow.next;
            temp = temp.next;
        }
        reverseLL(newHead);
        slow = head;
        return true;
    }
    public ListNode reverseLL(ListNode node){
        ListNode temp = node;
        ListNode prev = null;
        while(node != null){
            temp = node;
            node = node.next;
            temp.next = prev; 
            prev = temp;
        }
        return prev;
    }
}