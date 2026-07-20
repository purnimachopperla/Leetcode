class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;
        int max=0;
        int currentsum=0;
        int min=0;
        int currentmin=0;
        for(int num:nums)
        {
            currentsum=Math.max(num,currentsum+num);
            max=Math.max(currentsum,max);
            currentmin=Math.min(num,currentmin+num);
            min=Math.min(currentmin,min);

        }
        return Math.max(max,-min);
    }
}