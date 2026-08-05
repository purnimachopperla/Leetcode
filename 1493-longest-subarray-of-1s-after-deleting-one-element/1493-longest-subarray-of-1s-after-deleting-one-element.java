class Solution {
    public int longestSubarray(int[] nums) {
        int left=0;
        int right=0;
        int n=nums.length;
        int cnt=0;
        int maxlen=0;
        while(right<n)
        {
            if(nums[right]==0)
            {
                cnt++;
            }
            while(cnt>1)
            {
                if(nums[left]==0)
                {
                    cnt--;
                }
                left++;
            }
            if(cnt<=1)
            {
                maxlen=Math.max(maxlen,right-left+1);
            }

            right++;
        }
        return maxlen-1;
    }
}