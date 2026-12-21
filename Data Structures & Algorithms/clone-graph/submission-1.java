/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> mapNewNode = new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null) return null;

        if(mapNewNode.get(node)!=null){
            return mapNewNode.get(node);
        }

        Node newNode = new Node(node.val);

        mapNewNode.put(node, newNode);

        for(Node neighbor: node.neighbors){
            newNode.neighbors.add(cloneGraph(neighbor));
        }

        

        return newNode;

    }
}