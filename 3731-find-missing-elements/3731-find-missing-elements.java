class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums)
        {
            set.add(num);
        }
        int min=nums[0];
        int max=nums[0];
        for(int num:nums)
        {
            min=Math.min(min,num);
            max=Math.max(max,num);
        }
        List<Integer>list=new ArrayList<>();
        for(int i=min;i<=max;i++)
        {
            if(!set.contains(i))
            {
                list.add(i);
            }
        }
        return list;
    }
}