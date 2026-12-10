class Solution {
    Boolean compare(String str1, String str2, int currIndex, Map<Character, List<Character>> graphList){
        // if(str1.length() == str2.length()){
        //     for(int i=0; i<str1.length(); i++){
        //         if(str1.charAt(currIndex) == str2.charAt(currIndex)) continue;
        //         else{
        //             List<Character> li = graphList.getOrDefault(str1.charAt(currIndex), new ArrayList<>());
        //             li.add(str2.charAt(currIndex));
        //             graphList.put(str1.charAt(currIndex), li);
        //             return true;
        //         }
        //     }
        //     return true;
        // }

        if(currIndex>=str1.length()) return true;

        if(currIndex>=str2.length()) return false;

        if(str1.charAt(currIndex) == str2.charAt(currIndex)){
            return compare(str1, str2, currIndex+1, graphList);
        }

        else {
            List<Character> li = graphList.getOrDefault(
                str1.charAt(currIndex), new ArrayList<>()
            );
            li.add(str2.charAt(currIndex));
            graphList.put(str1.charAt(currIndex), li);
        }
        return true;
    }

    boolean dfs(Character c, Set<Character> visited,
                Set<Character> visiting, Stack<Character> st,
                Map<Character, List<Character>> graphList) {

        if (visiting.contains(c)) return false; // Cycle.
        if (visited.contains(c)) return true;

        List<Character> li = graphList.getOrDefault(c, new ArrayList<>());

        visiting.add(c);

        for (int i = 0; i < li.size(); i++) {
            if (!dfs(li.get(i), visited, visiting, st, graphList)) {
                return false;
            }
        }

        visiting.remove(c);
        visited.add(c); // Mark completed after exploring its neighbors.
        st.push(c);

        return true;
    }

    public String foreignDictionary(String[] words) {

        if(words.length==1) return words[0];
        Map<Character, List<Character>> graphList = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                graphList.putIfAbsent(c, new ArrayList<>());
            }
        }



        String currStr = words[0];
        for(int i=1; i<words.length; i++){
            if(!compare(currStr, words[i], 0, graphList)) return "";
            currStr = words[i];
        }

        Stack<Character> st = new Stack<>();
        Set<Character> visited = new HashSet<>();
        Set<Character> visiting = new HashSet<>();

        for (Character c : graphList.keySet()) {
            if (!dfs(c, visited, visiting, st, graphList)) {
                return "";
            }
        }

        StringBuffer res = new StringBuffer("");

        while (!st.isEmpty()) {
            res.append(st.pop());
        }

        return res.toString();
    }
}
