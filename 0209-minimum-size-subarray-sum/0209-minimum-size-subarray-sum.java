class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int l=0;
        int r=0;
        int sum=0;
        int len=0;
        int minl=Integer.MAX_VALUE;
        while(r<n)
        {
            sum+=nums[r];
            while(sum>=target)
            {
                len=r-l+1;
                minl=Math.min(len,minl);
                sum-=nums[l];
                l++;
            }
            r++;
            
        }
        if(minl == Integer.MAX_VALUE)
        {
            return 0;
        }
        return minl;
    }
}