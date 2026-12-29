class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        backtrack(digits, 0, new StringBuilder(), map, result);

        return result;
    }

    private void backtrack(String digits, int index, StringBuilder curr,
                        Map<Character, String> map, List<String> result) {

        // Base case
        if (curr.length() == digits.length()) {
            result.add(curr.toString());
            return;
        }

        String letters = map.get(digits.charAt(index));

        for (char ch : letters.toCharArray()) {
            curr.append(ch);                       // Choose
            backtrack(digits, index + 1, curr, map, result); // Explore
            curr.deleteCharAt(curr.length() - 1);   // Backtrack
        }
    }
}
