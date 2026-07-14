class Solution {
    public boolean check(int[] nums) {
        int count=0;
        int n=nums.length;
        for(int i=0;i<=n-2;i++)
        {
            if(nums[i]>nums[i+1])
            {
                count++;
            }
            if(i==n-2)
            {
                if(nums[n-1]>nums[0])
                {
                    count++;
                }
            }
        }
        if(count==1 || count==0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}