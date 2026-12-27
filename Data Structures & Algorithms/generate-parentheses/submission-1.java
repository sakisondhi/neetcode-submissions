class Solution {
    List<String> res;

    public void combinations(int num, int front, StringBuilder s) {
        if (num == 0 && front == 0) {
            res.add(s.toString());
            return;
        }

        if (num > 0) {
            s.append('(');
            combinations(num - 1, front + 1, s);
            s.deleteCharAt(s.length() - 1);
        }

        if (front > 0) {
            s.append(')');
            combinations(num, front - 1, s);
            s.deleteCharAt(s.length() - 1);
        }
    }

    public List<String> generateParenthesis(int n) {
        res = new ArrayList<>();
        combinations(n, 0, new StringBuilder(2 * n));
        return res;
    }
}
