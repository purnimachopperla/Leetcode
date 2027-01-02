class Solution {
    public int secondHighest(String s) {
        HashSet<Integer>set=new HashSet<>();
        for(char ch:s.toCharArray())
        {
            if(ch<='9' && ch>='0')
            {
                set.add(ch-'0');
            }
        }
        if(set.size()<2)
        {
            return -1;
        }
        int max=-1;
        int secmax=-1;
        for(int num:set)
        {
            if(max<num)
            {
                secmax=max;
                max=num;
            }
            else if(secmax<num)
            {
                secmax=num;
            }
        }
        return secmax;

    }
}