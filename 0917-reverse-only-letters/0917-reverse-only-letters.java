class Solution {
    public String reverseOnlyLetters(String s) {
        int l=0;
        int r=s.length()-1;
        char[] arr = s.toCharArray();
        while(l<=r)
        {
            char ch=arr[l];
            char ch1=arr[r];
            if(!Character.isLetter(ch))
            {
                l++;
            }
            else if(!Character.isLetter(ch1))
            {
                r--;
            }
            else
            {
                char ch2=arr[l];
                arr[l]=arr[r];
                arr[r]=ch2;
                l++;
                r--;
            }
        }
        return new String(arr);
    }
}