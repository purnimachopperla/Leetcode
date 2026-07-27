class Solution {
    public int maxProduct(int[] nums) {
       int n=nums.length;
       int prevmin=nums[0];
       int prevmax=nums[0];
       int maxi=nums[0];
       if(n==1)
       {
            return nums[0];
       }
       for(int i=1;i<n;i++)
       {
            int a=nums[i];
            int b=nums[i]*prevmin;
            int c=nums[i]*prevmax;
            int currentmin = Math.min(a, Math.min(b, c));
            int currentmax = Math.max(a, Math.max(b, c));
            maxi=Math.max(maxi,currentmax);
            prevmin=currentmin;
            prevmax=currentmax;
       } 
       return maxi;
    }
}