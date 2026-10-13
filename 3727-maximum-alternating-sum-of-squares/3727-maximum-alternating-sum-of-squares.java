/*class Solution {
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
}*/

class Solution {
    public long maxAlternatingSum(int[] nums) {
        int[] freq = new int[40001];
        long total = 0;

        for (int num : nums) {
            int x = Math.abs(num);
            freq[x]++;
            total += (long) x * x;
        }

        int need = nums.length / 2;
        long smallestSum = 0;

        for (int x = 0; x <= 40000 && need > 0; x++) {
            int take = Math.min(freq[x], need);

            smallestSum += (long) take * x * x;
            need -= take;
        }

        return total - 2 * smallestSum;
    }
}

