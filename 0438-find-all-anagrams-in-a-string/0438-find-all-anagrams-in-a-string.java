class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>list=new ArrayList<>();
        int l1=s.length();
        int l2=p.length();
        if(l1<l2)
        {
            return list;
        }
        HashMap<Character,Integer>map1=new HashMap<>();
        HashMap<Character,Integer>map2=new HashMap<>();
        for(int i=0;i<l2;i++)
        {
            char ch1=s.charAt(i);
            char ch2=p.charAt(i);
            map1.put(ch1,map1.getOrDefault(ch1,0)+1);
            map2.put(ch2,map2.getOrDefault(ch2,0)+1);
        }
        int l=0;
        int r=l2-1;
        while(r<l1-1)
        {
            if(map1.equals(map2))
            {
                list.add(l);
            }
            char lc=s.charAt(l);
            if(map1.get(lc)==1)
            {
                map1.remove(lc);
            }
            else
            {
                map1.put(lc,map1.get(lc)-1);
            }
            l++;
            r++;
            char rc=s.charAt(r);
            if(map1.containsKey(rc))
            {
                map1.put(rc,map1.get(rc)+1);
            }
            else
            {
                map1.put(rc,1);
            }
        }
        if(map1.equals(map2))
        {
            list.add(l);
        }
        return list;
    }
}