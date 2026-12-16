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
    // private boolean compareNodes(Node a, Node b){
    //     if(a.val==b.val && a.next==b.next && a.random==b.random)
    //         return true;
    //     return false;
    // }
    Node copyList(Node head, Map<Node, Node> nodeMap, Map<Node, Node> reverseNodeMap){
        if(head==null) return null;

        Node currNode = new Node(head.val);
        currNode.next = copyList(head.next, nodeMap, reverseNodeMap);
        nodeMap.put(head, currNode);
        reverseNodeMap.put(currNode, head);

        return currNode;
    }

    public Node copyRandomList(Node head) {
        if(head==null) return head;

        Map<Node, Node> nodeMap = new HashMap<>();
        Map<Node, Node> reverseNodeMap = new HashMap<>();

        Node newHead = copyList(head, nodeMap, reverseNodeMap);

        Node traverse = newHead;

        while(traverse != null){
            Node random1 = reverseNodeMap.get(traverse).random;
            traverse.random = (random1==null) ? null : nodeMap.get(random1);
            traverse = traverse.next;
        }

        return newHead;
    }
}
