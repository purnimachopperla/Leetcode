
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long arr[] = new long[n];
        arr[0] = nums[0];
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] + nums[i];
        }
        int l = 0;
        long min = Long.MAX_VALUE;
        for (int left = 0; left < n; left++) 
        {
            long leftAvg = arr[left] / (left + 1);
            long rightAvg = 0;
            if (left != n - 1) 
            {
                long rightSum = arr[n - 1] - arr[left];
                rightAvg = rightSum / (n - left - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (min > diff) 
            {
                min = diff;
                l = left;
            }
        }
        return l;
    }
}
