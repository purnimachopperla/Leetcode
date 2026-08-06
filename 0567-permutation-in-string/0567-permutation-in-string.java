class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1=s1.length();
        if(s1.length() > s2.length())
        {
            return false;
        }
        HashMap<Character,Integer>map=new HashMap<>();
        HashMap<Character,Integer>map1=new HashMap<>();
        for(int i=0;i<len1;i++)
        {
            char ch1=s1.charAt(i);
            char ch=s2.charAt(i);
            if(map.containsKey(ch))
            {
                map.put(ch,map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
            if(map1.containsKey(ch1))
            {
                map1.put(ch1,map1.get(ch1)+1);
            }
            else
            {
                map1.put(ch1,1);
            }
        }
        int l=0;
        int r=len1-1;
        while(r<s2.length()-1)
        {
            if(map.equals(map1))
            {
                return true;
            }
            char leftchar=s2.charAt(l);
            if(map.get(leftchar)==1)
            {
                map.remove(leftchar);
            }
            else
            {
                map.put(leftchar,map.get(leftchar)-1);
            }
            l++;
            r++;
            char rc=s2.charAt(r);
            if(map.containsKey(rc))
            {
                map.put(rc,map.get(rc)+1);
            }
            else
            {
                map.put(rc,1);
            }
        }
        return map.equals(map1);
    }
}