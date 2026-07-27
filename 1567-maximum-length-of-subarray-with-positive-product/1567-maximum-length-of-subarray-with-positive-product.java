class Solution {
    public int getMaxLen(int[] nums) {
        int n=nums.length;
        int neg=0;
        int pos=0;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]>0)
            {
                pos++;
                if(neg!=0)
                {
                    neg++;
                }
            }
            else if(nums[i]<0)
            {
                int temp = pos;

                if (neg == 0) {
                    pos = 0;
                    neg = temp + 1;
                } else {
                    pos = neg + 1;
                    neg = temp + 1;
                }
            }
            
            else
            {
                pos=0;
                neg=0;
            }
            if(pos>ans)
            {
                ans=pos;
            }
        }
        return ans;
    }
}