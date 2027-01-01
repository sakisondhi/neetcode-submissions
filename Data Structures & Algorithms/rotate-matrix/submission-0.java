class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;

        while (left < right) {

            int lr = left;
            int tb = top;
            int rl = right;
            int bt = bottom;

            while (lr < right) {
                int temp = matrix[top][lr];

                matrix[top][lr] = matrix[bt][left];
                matrix[bt][left] = matrix[bottom][rl];
                matrix[bottom][rl] = matrix[tb][right];
                matrix[tb][right] = temp;

                lr++;
                tb++;
                rl--;
                bt--;
            }

            // Move to the inner concentric layer
            top++;
            bottom--;
            left++;
            right--;
        }
    }
}