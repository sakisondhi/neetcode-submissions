class Solution {
    public String multiply(String num1, String num2) {
        int n = num1.length();
        int m = num2.length();

        int[] ans = new int[n + m];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                int a = num1.charAt(i) - '0';
                int b = num2.charAt(j) - '0';

                int sum = a * b + ans[i + j + 1];

                ans[i + j + 1] = sum % 10;
                ans[i + j] += sum / 10;
            }
        }

        StringBuilder res = new StringBuilder();

        for (int digit : ans) {
            if (res.length() == 0 && digit == 0) continue;
            res.append(digit);
        }

        return res.length() == 0 ? "0" : res.toString();
    }
}