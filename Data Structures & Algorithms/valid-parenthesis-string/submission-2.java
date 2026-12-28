class Solution {
    public boolean checkValidString(String s) {
        int openCount = 0;
        int starCount = 0;

        // Left to right: check for unmatched ')'
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') openCount++;
            else if (s.charAt(i) == '*') starCount++;
            else {
                if (openCount > 0) openCount--;
                else if (starCount > 0) starCount--;
                else return false;
            }
        }

        int closeCount = 0;
        starCount = 0;

        // Right to left: check for unmatched '('
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ')') closeCount++;
            else if (s.charAt(i) == '*') starCount++;
            else {
                if (closeCount > 0) closeCount--;
                else if (starCount > 0) starCount--;
                else return false;
            }
        }

        return true;
    }
}