class Solution {
    boolean traverse(Map<Integer, List<Integer> > graphList, int currNode, int[] visited, int prevNode){
        if(visited[currNode]==1) return false;

        visited[currNode]=1;
        List<Integer> neighbours = graphList.getOrDefault(currNode, new ArrayList<>());
        for(Integer node: neighbours){
            if(node==prevNode) continue;
            if(!traverse(graphList, node, visited, currNode)) return false;
        }

        return true;
    }
    public boolean validTree(int n, int[][] edges) {
        int[] visited = new int[n];

        Map<Integer, List<Integer> > graphList = new HashMap<>();

        for(int i=0; i<edges.length; i++){
            List<Integer> li = graphList.getOrDefault(edges[i][0], new ArrayList<>());
            li.add(edges[i][1]);
            graphList.put(edges[i][0], li);
            li = graphList.getOrDefault(edges[i][1], new ArrayList<>());
            li.add(edges[i][0]);
            graphList.put(edges[i][1], li);
        }

        boolean all = traverse(graphList, 0, visited, -1);
        if(!all) return false;

        for(int i=0; i<n; i++){
            if(visited[i]==0) return false;
        }
        return true;
    }
}
