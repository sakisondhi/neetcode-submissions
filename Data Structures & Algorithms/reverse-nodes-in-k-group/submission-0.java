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
    ListNode reverse(ListNode prev, ListNode head, int k){
        if(head==null) return null;
        ListNode traverse = head;
        int count=1;

        while(count!=k){
            traverse=traverse.next;
            if(traverse==null) break;
            count++;
        }
        if(count==k){
            ListNode nextItr = traverse.next;
            ListNode reverseTraverse = nextItr;

            traverse=head;
            ListNode prevTrav = prev;
            
            
            while(traverse != nextItr){
                ListNode nextTrav = traverse.next;
                traverse.next = prevTrav;
                prevTrav = traverse;
                traverse = nextTrav;
            }
            head.next = nextItr;
            if(prev != null) prev.next = prevTrav;

            reverse(head, nextItr, k);
            return prevTrav;
        }
        return head;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        
        return reverse(null, head, k);
    }
}
