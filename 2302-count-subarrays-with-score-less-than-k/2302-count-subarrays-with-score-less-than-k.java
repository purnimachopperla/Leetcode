class Solution {
    public long countSubarrays(int[] nums, long k) {
        int l = 0;
        int n = nums.length;
        long count = 0;
        long sum = 0;
        for (int r = 0; r < n; r++) 
        {
            sum += nums[r];
            while (l <= r && sum * (r - l + 1) >= k) 
            {
                sum -= nums[l];
                l++;
            }
            count += (r - l + 1);
        }
        return count;
    }
}
