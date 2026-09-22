class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int turns = 0;
        int num = tickets[k];
        for (int i = 0; i < tickets.length; i++) {

            if (i < k) {
                if (tickets[i] > num) {
                    turns += num;
                } else {
                    turns += tickets[i];
                }
            }
            else if (i == k) {
                turns += num;
            }
            else {
                if (tickets[i] >= num) {
                    turns += num - 1;
                } else {
                    turns += tickets[i];
                }
            }
        }
        return turns;
    }
}