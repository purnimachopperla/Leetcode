class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int index=Integer.MIN_VALUE;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<nums[i+1])
            {
                for(int j=n-1;j>=0;j--)
                {
                    if(nums[j]>nums[i])
                    {
                        int temp=nums[j];
                        nums[j]=nums[i];
                        nums[i]=temp;
                        index=i;
                        break;
                    }
                }
                break;
            }
        }
        if(index==Integer.MIN_VALUE)
        {
            index=-1;
        }
        int left=index+1;
        int right=n-1;
        while(left<=right)
        {
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}