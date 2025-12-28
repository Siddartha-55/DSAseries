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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        int sum = temp1.val + temp2.val;
        ListNode ans = new ListNode(sum % 10);
        ListNode sol = ans;
        int carry = sum / 10;
        temp1 = temp1.next;
        temp2 = temp2.next;
        while(temp1 != null && temp2 != null){
            sum = carry + temp1.val + temp2.val;
            ListNode newNode = new ListNode(sum % 10);
            ans.next = newNode;
            ans = ans.next;
            carry = sum / 10;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        while(temp1 != null){
            sum = carry + temp1.val;
            ListNode newNode = new ListNode(sum % 10);
            ans.next = newNode;
            ans = ans.next;
            carry = sum / 10;
            temp1 = temp1.next;
        }
        while(temp2 != null){
            sum = carry + temp2.val;
            ListNode newNode = new ListNode(sum % 10);
            ans.next = newNode;
            ans = ans.next;
            carry = sum / 10;
            temp2 = temp2.next;
        }
        if(carry != 0){
            ListNode newNode = new ListNode(carry);
            ans.next = newNode;
        }
        return sol;
    }
}