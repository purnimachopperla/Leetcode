class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
       int n=nums1.length;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i=0;i<n;i++)
       {
            for(int j=0;j<n;j++)
            {
                int sum1=nums1[i]+nums2[j];
                map.put(sum1,map.getOrDefault(sum1,0)+1);
            }
       }
       HashMap<Integer,Integer>map2=new HashMap<>();
       int ans=0;
       for(int i=0;i<n;i++)
       {
            for(int j=0;j<n;j++)
            {
                int sum2=nums3[i]+nums4[j];
                int need = -sum2;
                if(map.containsKey(need))
                {
                    ans += map.get(need);
                }
                
            }
       }
       return ans;

    }
}