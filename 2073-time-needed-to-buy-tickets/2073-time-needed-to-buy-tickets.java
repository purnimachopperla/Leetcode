import java.util.ArrayDeque;

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < tickets.length; i++) 
        {
            dq.add(i);
        }
        int time = 0;
        while (!dq.isEmpty()) 
        {
            int i = dq.poll();
            tickets[i]--;
            time++;
            if (i == k && tickets[i] == 0) 
            {
                break;
            }
            if (tickets[i] > 0) 
            {
                dq.add(i);
            }
        }
        return time;
    }
}