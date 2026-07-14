class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int max=nums[n-1];
        int secmax=0;
        int thirdmax=0,secmaxindex=0;
        int count=0;
        if(n==2)
        {
            return max;
        }
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<max)
            {
                secmax=nums[i];
                secmaxindex=i;
                break;
            }
        }
        for(int i=secmaxindex-1;i>=0;i--)
        {
            if(nums[i]<secmax)
            {
                thirdmax=nums[i];
                count++;
                break;
            }
        }
        if(count==0)
        {
            return max;
        }
        return thirdmax;
    }
}