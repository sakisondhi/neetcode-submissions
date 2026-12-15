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
        ListNode t1 = l1, t2 = l2;
        
        int sum = ((t1!=null) ? t1.val : 0) +
                        ((t2!=null) ? t2.val : 0) ;
        int carry = sum/10;
        ListNode newN = new ListNode(sum%10);
        ListNode prev = newN, head=newN;
        t1 = t1.next;
        t2 = t2.next;
        while(!(t1==null && t2==null)){
            sum = ((t1!=null) ? t1.val : 0) +
                        ((t2!=null) ? t2.val : 0) +
                        carry;
            carry = sum/10;
            newN = new ListNode();
            newN.val = sum%10;
            prev.next = newN;
            prev=newN;
            if(t1!=null) t1 = t1.next;
            if(t2!=null) t2 = t2.next;

            // ListNode li = new Node(sum%10);
        }
        if(carry !=0){
            prev.next = new ListNode(carry);
        }
        return head;
    }
}
