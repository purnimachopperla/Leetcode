class Solution {
    boolean isSub(String s,String p,int[] removable,int k){
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<=k;i++){
            set.add(removable[i]);
        }
        // System.out.println(set);
        int i=0;int j=0;
        while(i<s.length() && j<p.length()){
            if(s.charAt(i)==p.charAt(j) && !set.contains(i)){
                i+=1;
                j+=1;
            }
            else{
                i+=1;
            }
        }
        return j==p.length();
    }
    int binarySearch(String s,String p,int[] removable){
        int l=0;int h=removable.length-1;
        int ans=-1;
        while(l<=h){
            int m=(l+h)/2;
            // System.out.println("Mid is "+m);
            if(isSub(s,p,removable,m)){
                ans=m+1;
                l=m+1;
            }
            else{
                h=m-1;
            }
        }
        return ans;
    }
    public int maximumRemovals(String s, String p, int[] removable) {
        int ans= binarySearch(s,p,removable);
        if(ans==-1) return 0;
        return ans;
    }
}