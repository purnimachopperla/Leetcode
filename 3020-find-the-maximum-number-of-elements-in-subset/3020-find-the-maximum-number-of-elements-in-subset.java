import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {
        HashMap<Long, Integer> freq = new HashMap<>();

        for (int x : nums) {
            long v = x;
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }

        int ans = 1;

        // Handle 1 separately
        if (freq.containsKey(1L)) {
            int f = freq.get(1L);
            ans = (f % 2 == 0) ? f - 1 : f;
        }

        for (long start : freq.keySet()) {
            if (start == 1L) continue;

            long x = start;
            int len = 0;

            while (freq.containsKey(x)) {
                int f = freq.get(x);

                if (f >= 2) {
                    len += 2;

                    // Prevent overflow
                    if (x > (long) Math.sqrt(Long.MAX_VALUE))
                        break;

                    x = x * x;
                } else {
                    len += 1;
                    break;
                }
            }

            // Length must be odd
            if (len % 2 == 0)
                len--;

            ans = Math.max(ans, len);
        }

        return ans;
    }
}