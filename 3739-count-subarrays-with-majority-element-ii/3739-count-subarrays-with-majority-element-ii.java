class Solution {
    class BIT {
        int[] bit;

        BIT(int n) {
            bit = new int[n + 2];
        }

        void update(int i, int val) {
            while (i < bit.length) {
                bit[i] += val;
                i += i & -i;
            }
        }

        int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += bit[i];
                i -= i & -i;
            }
            return sum;
        }
    }

    public long countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;

        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int val = (nums[i] == target) ? 1 : -1;
            prefix[i + 1] = prefix[i] + val;
        }

        int offset = n + 1;
        BIT bit = new BIT(2 * n + 5);

        long ans = 0;

        bit.update(offset, 1);

        for (int i = 1; i <= n; i++) {
            int idx = prefix[i] + offset;

            ans += bit.query(idx - 1);

            bit.update(idx, 1);
        }

        return ans;
    }
}