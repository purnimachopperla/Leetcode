import java.util.ArrayDeque;
class Solution {
    public String predictPartyVictory(String senate) 
    {
        int n = senate.length();
        ArrayDeque<Integer> q1 = new ArrayDeque<>(); // Radiant
        ArrayDeque<Integer> q2 = new ArrayDeque<>(); // Dire
        for (int i = 0; i < n; i++) 
        {
            if (senate.charAt(i) == 'R') 
            {
                q1.add(i);
            } else {
                q2.add(i);
            }
        }
        // Continue until one party has no senators
        while (!q1.isEmpty() && !q2.isEmpty()) 
        {
            int r = q1.poll();
            int d = q2.poll();
            if (r < d) {
                // Radiant acts first
                q1.add(r + n);
            } 
            else {
                // Dire acts first
                q2.add(d + n);
            }
        }
        if (q1.isEmpty()) {
            return "Dire";
        } else {
            return "Radiant";
        }
    }
}