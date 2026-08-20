class Solution {
    public int findPeakElement(int[] nums) {
        int maxindex=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            if(max<nums[i])
            {
                maxindex=i;
                max=nums[i];
            }
        }
        return maxindex;
    }
}