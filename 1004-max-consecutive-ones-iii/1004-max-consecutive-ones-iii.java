class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int n=nums.length;
        int maxl=0;
        for(int i=0;i<n;i++)
        {
            int zeros=0;
            for(int j=i;j<n;j++)
            {
                if(nums[j]==0)
                {
                    zeros++;
                }
                if(zeros<=k)
                {
                    int len=j-i+1;
                    maxl=Math.max(len,maxl);
                }
                else
                {
                    break;
                }

            }

        }
        return maxl;
    }
}