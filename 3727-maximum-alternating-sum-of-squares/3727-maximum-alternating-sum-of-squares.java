
import java.util.*;

class Solution {
    public long maxAlternatingSum(int[] nums) {
        int[] sorted = Arrays.stream(nums)
            .boxed()
            .sorted(Comparator.comparingInt(Math::abs))
            .mapToInt(Integer::intValue)
            .toArray();

        long minans = 0;
        long maxans = 0;
        int n = nums.length;

        for (int i = 0; i < n / 2; i++) {
            minans += (long) sorted[i] * sorted[i];
        }

        for (int i = n / 2; i < n; i++) {
            maxans += (long) sorted[i] * sorted[i];
        }

        return maxans - minans;
    }
}
