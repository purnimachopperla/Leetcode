class Solution {
    public int firstMissingPositive(int[] nums) {
        int p=1;
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n;i++)
        {
            if(nums[i]==p)
            {
                p++;
            }
        }
        return p;
    }
}