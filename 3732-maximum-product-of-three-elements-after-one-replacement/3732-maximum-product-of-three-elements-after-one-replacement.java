class Solution {
    public long maxProduct(int[] nums) {
        long max1=Long.MIN_VALUE;
        long max2=Long.MIN_VALUE;
        long min1=Long.MAX_VALUE;
        long min2=Long.MAX_VALUE;
        for(long num:nums)
        {
            if(max1<num)
            {
                max2=max1;
                max1=num;
            }
            else if(max2<num)
            {
                max2=num;
            }
            if(min1>num)
            {
                min2=min1;
                min1=num;
            }
            else if(min2>num)
            {
                min2=num;
            }
        }
        
        long p1=max1*max2;
        long p2=min1*min2;
        long p3 = Math.abs(min1 * max1);
        long ans=Math.max(p1,Math.max(p2,p3));
        return ans*100000L;
    }
}