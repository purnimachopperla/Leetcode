class Solution {
    public int maximumDifference(int[] nums) {
        int n=nums.length;
        int diff=0;
        int min=nums[0];
        for(int i=1;i<n;i++)
        {
            min=Math.min(min,nums[i]);
            diff=Math.max(diff,nums[i]-min);
        }
        if(diff==0)
        {
            return -1;
        }
        return diff;
    }

}