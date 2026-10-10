class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int[] diff = new int[n];

        long k = (long) k1 + k2;
        long total = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            total += diff[i];
            max = Math.max(max, diff[i]);
        }

        if (total <= k) {
            return 0;
        }

        int low = 0, high = max;

        // Find the minimum possible maximum difference
        while (low < high) {
            int mid = low + (high - low) / 2;
            long needed = 0;

            for (int d : diff) {
                if (d > mid) {
                    needed += d - mid;
                }
            }

            if (needed <= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        int limit = low;
        long needed = 0;
        long ans = 0;

        for (int d : diff) {
            if (d > limit) {
                needed += d - limit;
                ans += (long) limit * limit;
            } else {
                ans += (long) d * d;
            }
        }

        // Distribute leftover operations among differences equal to limit
        long remaining = k - needed;
        ans -= remaining * (2L * limit - 1);

        return ans;
    }
}