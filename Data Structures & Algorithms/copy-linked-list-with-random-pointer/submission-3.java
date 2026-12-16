/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node traverse = head;
        if(head==null) return null;

        while(traverse != null){
            Node newNode = new Node(traverse.val);
            newNode.next = traverse.next;
            traverse.next = newNode;
            traverse = newNode.next;
        }

        Node resHead = head.next;
        traverse = head;
        while(traverse != null){
            Node currNode = traverse.next;
            if(traverse.random != null){
                currNode.random = traverse.random.next;
            }else{
                currNode.random=null;
            }

            traverse = currNode.next;

            if(traverse != null) {
                currNode.next = traverse.next;
            }
        }
        return resHead;
    }
}
