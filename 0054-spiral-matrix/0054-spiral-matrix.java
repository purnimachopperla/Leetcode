class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int left=0;
        int top=0;
        int bottom=matrix.length-1;
        int right=matrix[0].length-1;
        List<Integer> set = new ArrayList<>();
        while((left<=right)&&(top<=bottom))
        {
            for(int i=left;i<=right;i++)
            {
                set.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++)
            {
                set.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom)
            {
            for(int i=right;i>=left;i--)
            {
                set.add(matrix[bottom][i]);
            }
             bottom--;
            }
           
            if(left<=right)
            {
            for(int i=bottom;i>=top;i--)
            {
                set.add(matrix[i][left]);
            }
            left++;
            }
            

        }
        return set;
               
    }
}