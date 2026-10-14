/*class Solution {
static public String maxSumOfSquares(int num, int sum) {
    StringBuilder ans = new StringBuilder();

    for (int i = 0; i < num; i++) {
        ans.append('9');
    }

    for (int i = num - 1; i >= 0; i--) {
        while (ans.charAt(i) - '0' > 0) {
            int s = 0;

            for (int j = 0; j < ans.length(); j++) {
                s += ans.charAt(j) - '0';
            }

            if (s == sum) {
                return ans.toString();
            }

            int temp = ans.charAt(i) - '0';
            temp--;

            ans.setCharAt(i, (char) (temp + '0'));
        }

        // Check after all digits have been reduced
        int s = 0;
        for (int j = 0; j < ans.length(); j++) {
            s += ans.charAt(j) - '0';
        }

        if (s == sum) {
            return ans.toString();
        }
    }

    return sum == 0 ? "0".repeat(num) : "";
}}*/

class Solution {
    public String maxSumOfSquares(int num, int sum) {
        if (sum > num * 9) {
            return "";
        }

        StringBuilder ans = new StringBuilder();

        while (sum >= 9) {
            ans.append('9');
            sum -= 9;
        }

        if (sum > 0) {
            ans.append((char) ('0' + sum));
        }

        while (ans.length() < num) {
            ans.append('0');
        }

        return ans.toString();
    }
}
