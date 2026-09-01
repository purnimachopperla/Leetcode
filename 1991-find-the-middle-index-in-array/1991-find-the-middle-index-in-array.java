class Solution {
    public int findMiddleIndex(int[] nums) {
        int totsum=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            totsum+=nums[i];
        }
        int leftsum=0;
        for(int i=0;i<n;i++)
        {
            if(leftsum==(totsum-leftsum-nums[i]))
            {
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}