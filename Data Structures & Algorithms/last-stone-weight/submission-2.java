class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int s: stones) {
            pq.offer(s);
        }

        while(pq.size() > 1) {
            int mx = pq.poll();
            int mx2 = pq.poll();
            if (mx != mx2) {
                pq.offer(mx - mx2);
            }
        }

        return pq.size() == 0 ? 0 : pq.peek();
    }
}
