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
    public ListNode mergeKLists(ListNode[] lists) {
        // fill priorityQueue
        Queue<ListNode> pq = new PriorityQueue<>((ListNode a, ListNode b) -> {
            return Integer.compare(a.val, b.val);
        });

        for(int i=0; i<lists.length; i++){
            if(lists[i]==null) continue;
            pq.offer(lists[i]);
        }

        // trvaerser priorityQueue
        if(pq.size()==0) return null;

        ListNode head = pq.poll();
        if(head.next!=null) pq.offer(head.next);
        ListNode traverse = head;
        while(!pq.isEmpty()){
            traverse.next = pq.poll();
            traverse = traverse.next;
            if(traverse.next!=null) pq.offer(traverse.next);
        }

        return head;
    }
}
