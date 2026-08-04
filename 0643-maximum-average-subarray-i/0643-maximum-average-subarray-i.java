class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int sum=0;
        int l=0;
        int r=0;
        int max=Integer.MIN_VALUE;
        for(int i=l;i<k;i++)
        {
            sum+=nums[i];
        }
        r=k-1;
        max=Math.max(max,sum);
        while(r<n-1)
        {
            sum-=nums[l];
            l++;
            r++;
            sum+=nums[r];
            max=Math.max(max,sum);
        }
        return (double)max/k;

        
    }
}