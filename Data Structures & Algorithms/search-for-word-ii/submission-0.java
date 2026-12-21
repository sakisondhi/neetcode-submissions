class TrieNode{
    TrieNode[] next;
    Character val;
    Boolean end;
    String word;

    TrieNode(Character val){
        this.val = val;
        this.next = new TrieNode[26];
        end = false;
    } 
}

class Solution {
    List<String> res;
    public void makeTrie(String word, TrieNode root){
        TrieNode traverse = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (traverse.next[idx] == null) {
                traverse.next[idx] = new TrieNode(word.charAt(i));
            }

            traverse = traverse.next[idx];
        }

        traverse.end = true;
        traverse.word = word;
    }

    void dfs(char[][] board, int[][] visited, int x, int y, TrieNode root){
        if (x < 0 || y < 0 || 
            x >= board.length || y >= board[0].length) return;

        if (visited[x][y] == 1) return;

        TrieNode node = root.next[board[x][y] - 'a'];

        if (node == null) return;

        if (node.end) {
            res.add(node.word);
            node.end = false;
        }

        visited[x][y] = 1;

        dfs(board, visited, x + 1, y, node);
        dfs(board, visited, x - 1, y, node);
        dfs(board, visited, x, y + 1, node);
        dfs(board, visited, x, y - 1, node);

        // Backtracking
        visited[x][y] = 0;
    }

    
    public List<String> findWords(char[][] board, String[] words) {
        // Collections.sort(words);

        // make trie
        TrieNode root = new TrieNode(null);

        for (String word : words) {
            makeTrie(word, root);
        }
        // dfs
        int[][] visited = new int[board.length][board[0].length];
        res = new ArrayList<>();

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                dfs(board, visited, i, j, root);
            }
        }

        return res;

        
    }
}
