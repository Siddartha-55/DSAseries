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
        long num1 = 0, num2 = 0;
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        while(l1 != null && l2 != null){
            s1.push(l1.val);
            s2.push(l2.val);
            l1 = l1.next;
            l2 = l2.next;
        }
        while(l1 != null){
            s1.push(l1.val);
            l1 = l1.next;
        }
        while(l2 != null){
            s2.push(l2.val);
            l2 = l2.next;
        }
        
        int carry = 0;
        int sum = s1.pop() + s2.pop();
        ListNode ans = new ListNode(sum % 10);
        carry = sum / 10;
        
        while(!s1.isEmpty() && !s2.isEmpty()){
            sum = carry + s1.pop() + s2.pop();
            ListNode newNode = new ListNode(sum % 10);
            newNode.next = ans;
            ans = newNode;
            carry = sum / 10;
        }
        while(!s1.isEmpty()){
            sum = carry + s1.pop();
            ListNode newNode = new ListNode(sum % 10);
            newNode.next = ans;
            ans = newNode;
            carry = sum / 10;
        }
        while(!s2.isEmpty()){
            sum = carry + s2.pop();
            ListNode newNode = new ListNode(sum % 10);
            newNode.next = ans;
            ans = newNode;
            carry = sum / 10;
        }

        if(carry > 0) {
            ListNode newNode = new ListNode(carry);
            newNode.next = ans;
            ans = newNode;
        }

        return ans;
    }
}