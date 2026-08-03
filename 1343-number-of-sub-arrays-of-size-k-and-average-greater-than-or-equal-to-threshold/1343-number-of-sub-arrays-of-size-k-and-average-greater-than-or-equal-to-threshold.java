class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l=0;
        int r=k-1;
        int sum=0;
        int max=Integer.MIN_VALUE;
        int cnt=0;
        float avg=0;
        for(int i=l;i<=r;i++)
        {
            sum+=arr[i];
        }
        avg=(float)sum/k;
        if(avg>=threshold)
            {
                cnt++;
            }
        while(r<arr.length-1)
        {
            sum-=arr[l];
                l++;
                r++;
                sum=sum+arr[r];
                avg=(float)sum/k;
                if(avg>=threshold)
                {
                    cnt++;
                }
        }
        return cnt;
    }
}