class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums)
        {
            set.add(num);
        }
        int miss=1;
        for(int i=0;i<nums.length;i++)
        {
            if(!set.contains(miss))
            {
                return miss;
            }
            miss++;
        }
     return miss;   
    }
}