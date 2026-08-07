class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int curprefix=0;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            curprefix+=nums[i];
            int need=curprefix-k;
            if(map.containsKey(need))
            {
                ans+=map.get(need);
            }
            map.put(curprefix,map.getOrDefault(curprefix,0)+1);
        }
        return ans;
    }
}