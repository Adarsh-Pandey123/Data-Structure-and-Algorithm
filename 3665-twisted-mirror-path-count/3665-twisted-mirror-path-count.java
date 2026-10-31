
import java.util.*;

class Solution {
    static final int MOD = 1_000_000_007;

    public int uniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // ways[j][0] = ways entering from left
        // ways[j][1] = ways entering from above
        int[][] ways = new int[n][2];

        // Starting position
        ways[0][1] = 1;

        // Initialize first row
        for (int j = 1; j < n && grid[0][j - 1] == 0; j++) {
            ways[j][0] = 1;
        }

        // Process remaining rows
        for (int i = 1; i < m; i++) {

            // First column
            if (grid[i - 1][0] == 0 && ways[0][1] == 1) {
                ways[0][1] = 1;
            } else {
                ways[0][1] = 0;
            }
            ways[0][0] = 0;

            for (int j = 1; j < n; j++) {

                int left = ways[j - 1][0];
                int up = ways[j][1];

                int fromLeft;
                int fromUp;

                // Coming from left
                if (grid[i][j - 1] == 0) {
                    fromLeft = (left + ways[j - 1][1]) % MOD;
                } else {
                    fromLeft = ways[j - 1][1];
                }

                // Coming from above
                if (grid[i - 1][j] == 0) {
                    fromUp = (up + ways[j][0]) % MOD;
                } else {
                    fromUp = ways[j][0];
                }

                ways[j][0] = fromLeft;
                ways[j][1] = fromUp;
            }
        }

        return (ways[n - 1][0] + ways[n - 1][1]) % MOD;
    }
}
