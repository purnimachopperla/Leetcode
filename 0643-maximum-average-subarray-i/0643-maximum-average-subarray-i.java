class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int l = 0;
        int r = k - 1;
        int sum = 0;
        int maxi = Integer.MIN_VALUE;

        while (r < n) {
            if (l == 0) {
                for (int i = l; i <= r; i++) {
                    sum += nums[i];
                }
                maxi = Math.max(maxi, sum);

                l++;
                r++;
            } else {
                if (r == n) break;

                sum -= nums[l - 1];
                sum += nums[r];

                maxi = Math.max(maxi, sum);

                l++;
                r++;
            }
        }

        return (double) maxi / k;
    }
}