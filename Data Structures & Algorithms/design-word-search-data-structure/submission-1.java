class Node{
    Node[] nextNode;
    int val;

    Node(int val){
        this.val = val;
        nextNode = new Node[27];
    }
}

class WordDictionary {
    Node rootNode;

    public WordDictionary() {
        rootNode = new Node(-1);
    }

    public void addWord(String word) {
        Node currentNode = rootNode;
        // currentNode.nextNode[word.charAt(0)-'a'] = new Node(word.charAt(0)-'a');
        // currentNode = currentNode.nextNode[word.charAt(0)-'a'];
        for(int i=0; i<word.length(); i++){
            int currentCharVal = word.charAt(i)-'a';
            if(currentNode.nextNode[currentCharVal]==null){
                currentNode.nextNode[currentCharVal]= new Node(currentCharVal);
            } 
            currentNode = currentNode.nextNode[currentCharVal];
        }
        currentNode.nextNode[26] = new Node(-2);
    }

    boolean traverse(String word, int currentIndex, Node currentNode){
        if(currentNode==null) return false;
        
        if(currentIndex==word.length()){
            if(currentNode.nextNode[26]!=null) return true;
            return false;
        }

        int currentCharVal = word.charAt(currentIndex)-'a';
        if(currentCharVal == ('.'-'a')){
            Node nextNodeConsider = null;
            boolean res = false;
            for(int i=0; i<26; i++){
                if(currentNode.nextNode[i]!=null){
                    nextNodeConsider = currentNode.nextNode[i];
                    res = res || traverse(word, currentIndex+1, nextNodeConsider);
                }
            }
            return res;
        }

        if(currentNode.nextNode[currentCharVal]==null) return false;

        return traverse(word, currentIndex+1, currentNode.nextNode[currentCharVal]);

        // for(int i=0; i<26; i++){
        //         if(currentNode.nextNode[currentCharVal]!=null){
        //             nextNodeConsider = currentNode.nextNode[i];
        //             res = res || traverse(word, currentIndex+1, nextNodeConsider);
        //         }
        //     }

    }

    public boolean search(String word) {
        // Node traverseNode = rootNode;
        return traverse(word, 0, rootNode);


        // for(int i=0; i<word.length; i++){
        //     int currentCharVal = word.charAt(i)-'a';
        //     if(currentCharVal == ('.'-'a')){
        //         Node nextNode = null;
        //         for(int i=0; i<26; i++){
        //             if(traverseNode.nextNode[i]!=null){
        //                 nextNode = traverseNode.nextNode[i];
                        
        //             }
        //         }
        //     }
        //     traverseNode.nextNode[]
        // }
    }
}
