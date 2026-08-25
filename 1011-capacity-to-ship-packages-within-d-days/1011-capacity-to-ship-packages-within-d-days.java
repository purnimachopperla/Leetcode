class Solution {
    public int shipWithinDays(int[] weights, int reqdays) {
        int max=weights[0];
        int sum=weights[0];
        for(int i=1;i<weights.length;i++)
        {
            sum=sum+weights[i];
            max=Math.max(max,weights[i]);
        }
        int left=max;
        int right=sum;
        while(left<=right)
        {
            int days=1;
            int load=0;
            int mid=left+(right-left)/2;
            for(int i=0;i<weights.length;i++)
            {
                if(load+weights[i]<=mid)
                {
                    load+=weights[i];
                }
                else
                {
                    load=weights[i];
                    days+=1;
                }
            }
            if(days<=reqdays)
            {
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }
        }
        return left;

    }
}