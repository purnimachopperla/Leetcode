class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr=new int[2];
        Arrays.fill(arr,-1);
        int left=0;
        int right=nums.length-1;
        int found=Integer.MAX_VALUE;
        int found1=0;
        while(left<=right)
        {
            int mid=(left+right)/2;
            if(nums[mid]==target)
            {
                found=mid;
                right=mid-1;
            }
            else if(nums[mid]<target)
            {
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }
        if(found==Integer.MAX_VALUE)
        {
            return arr;
        }
        arr[0]=found;
        left=0;
        right=nums.length-1;
        while(left<=right)
        {
            int mid=(left+right)/2;
            if(nums[mid]==target)
            {
                found=mid;
                left=mid+1;
            }
            else if(nums[mid]<target)
            {
                
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }
        arr[1]=found;
        return arr;
    }
}