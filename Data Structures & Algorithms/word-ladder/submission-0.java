class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int count=0;
        Set<String> words = new HashSet<>();
        for(String s : wordList){
            words.add(s);
        }
        if(!words.contains(endWord) || beginWord.equals(endWord)) 
        return 0;

        Queue<String> q = new ArrayDeque<>();

        q.offer(beginWord);

        while(!q.isEmpty()){
            count++;
            for (int i = q.size(); i > 0; i--) {
                String node = q.poll();
                if (node.equals(endWord)) return count;
                for (int j = 0; j < node.length(); j++) {
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == node.charAt(j)) continue;
                        String nei = node.substring(0, j) + c + node.substring(j + 1);
                        if (words.contains(nei)) {
                            q.offer(nei);
                            words.remove(nei);
                        }
                    }
                }
            }
        }
        return 0;
    }
}
