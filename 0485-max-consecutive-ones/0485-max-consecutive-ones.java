class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int sum=0;
        int maxones=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==1)
            {
                sum++;
                maxones=Math.max(maxones,sum);
            }
            else
            {
                sum=0;
            }
            
        }
        return maxones;
    }
}