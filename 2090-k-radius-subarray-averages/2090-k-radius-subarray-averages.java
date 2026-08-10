class Solution {
    public int[] getAverages(int[] nums, int k) {

        int n = nums.length;
        int[] arr = new int[n];

        Arrays.fill(arr, -1);

        if (k == 0) {
            for (int i = 0; i < n; i++) {
                arr[i] = nums[i];
            }
            return arr;
        }

        int window = 2 * k + 1;

        if (window > n) {
            return arr;
        }

        long sum = 0;

        for (int i = 0; i < window; i++) {
            sum += nums[i];
        }

        int center = k;

        while (center < n - k) {

            arr[center] = (int)(sum / window);

            if (center + k + 1 < n) {
                sum -= nums[center - k];
                sum += nums[center + k + 1];
            }

            center++;
        }

        return arr;
    }
}