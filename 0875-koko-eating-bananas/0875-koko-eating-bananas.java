class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        // Find the maximum pile
        for (int pile : piles) 
        {
            right = Math.max(right, pile);
        }
        while (left < right) 
        {
            int mid = left + (right - left) / 2;
            int hours = 0;
            // Calculate hours needed with speed = mid
            for (int pile : piles) 
            {
                hours += Math.ceil((double) pile / mid);
            }
            if (hours <= h) 
            {
                // Speed works, try a smaller speed
                right = mid;
            } else 
            {
                // Speed is too slow
                left = mid + 1;
            }
        }

        return left;
    }
}