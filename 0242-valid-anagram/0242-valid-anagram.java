class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>map=new HashMap<>();
        HashMap<Character,Integer>map1=new HashMap<>();
        if(s.length()!=t.length())
        {
            return false;
        }
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            char ch1=t.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            map1.put(ch1,map1.getOrDefault(ch1,0)+1);
        }
        return map.equals(map1);

        
    }
}