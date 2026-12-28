class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n=matrix.length, m=matrix[0].length;
        int top=-1, bottom = n, left=-1, right=m;

        List<Integer> ans = new ArrayList<>();

        int i = 0, j = 0;

        while (ans.size() < n * m) {

            // Move right
            for (j = left + 1; j < right; j++) {
                ans.add(matrix[top + 1][j]);
            }
            top++;

            // Move down
            for (i = top + 1; i < bottom; i++) {
                ans.add(matrix[i][right - 1]);
            }
            right--;

            // Move left
            if (top + 1 < bottom) {
                for (j = right - 1; j > left; j--) {
                    ans.add(matrix[bottom - 1][j]);
                }
                bottom--;
            }

            // Move up
            if (left + 1 < right) {
                for (i = bottom - 1; i > top; i--) {
                    ans.add(matrix[i][left + 1]);
                }
                left++;
            }
        }

        return ans;

    }
}
