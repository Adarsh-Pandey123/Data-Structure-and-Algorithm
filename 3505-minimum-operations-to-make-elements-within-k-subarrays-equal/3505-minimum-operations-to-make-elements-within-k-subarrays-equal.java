class Solution {

    class SlidingMedian {
        TreeMap<Integer, Integer> low = new TreeMap<>();
        TreeMap<Integer, Integer> high = new TreeMap<>();

        long lowSum = 0;
        long highSum = 0;
        int lowSize = 0;
        int highSize = 0;

        void addToLow(int val) {
            low.put(val, low.getOrDefault(val, 0) + 1);
            lowSum += val;
            lowSize++;
        }

        void addToHigh(int val) {
            high.put(val, high.getOrDefault(val, 0) + 1);
            highSum += val;
            highSize++;
        }

        void removeFromLow(int val) {
            int count = low.get(val);

            if (count == 1) {
                low.remove(val);
            } else {
                low.put(val, count - 1);
            }

            lowSum -= val;
            lowSize--;
        }

        void removeFromHigh(int val) {
            int count = high.get(val);

            if (count == 1) {
                high.remove(val);
            } else {
                high.put(val, count - 1);
            }

            highSum -= val;
            highSize--;
        }

        void rebalance() {
            while (lowSize > highSize + 1) {
                int val = low.lastKey();
                removeFromLow(val);
                addToHigh(val);
            }

            while (lowSize < highSize) {
                int val = high.firstKey();
                removeFromHigh(val);
                addToLow(val);
            }
        }

        void add(int val) {
            if (low.isEmpty() || val <= low.lastKey()) {
                addToLow(val);
            } else {
                addToHigh(val);
            }

            rebalance();
        }

        void remove(int val) {
            if (low.containsKey(val)) {
                removeFromLow(val);
            } else {
                removeFromHigh(val);
            }

            rebalance();
        }

        long getCost() {
            long median = low.lastKey();

            return median * lowSize - lowSum
                 + highSum - median * highSize;
        }
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;

        long[] cost = new long[n - x + 1];

        SlidingMedian sm = new SlidingMedian();

        for (int i = 0; i < x; i++) {
            sm.add(nums[i]);
        }

        cost[0] = sm.getCost();

        for (int i = x; i < n; i++) {
            sm.remove(nums[i - x]);
            sm.add(nums[i]);

            cost[i - x + 1] = sm.getCost();
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        for (int j = 1; j <= k; j++) {

            Arrays.fill(curr, INF);

            for (int i = 1; i <= n; i++) {

                curr[i] = curr[i - 1];

                if (i >= x && prev[i - x] != INF) {
                    long take = prev[i - x] + cost[i - x];

                    curr[i] = Math.min(curr[i], take);
                }
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }
}
