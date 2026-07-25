class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int left=0,middle=0,right=n-1;
        while(middle<=right)
        {
            if(nums[middle]==0)
            {
                int temp=nums[middle];
                nums[middle]=nums[left];
                nums[left]=temp;
                left++;
                middle++;
            }
            else if(nums[middle]==2)
            {
                int temp=nums[middle];
                nums[middle]=nums[right];
                nums[right]=temp;
                right--;
            }
            else
            {
                middle++;
            }
        }
    }
}