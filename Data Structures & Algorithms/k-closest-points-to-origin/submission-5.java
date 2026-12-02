class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] res = new int[k][2];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            long da = (long)a[0]*a[0] + a[1]*(long)a[1];
            long db = b[0]*(long)b[0] + (long)b[1]*b[1];
            return Long.compare(db, da);
        });

        for(int[] pt: points) {
            pq.offer(pt);
            if (pq.size() > k) pq.poll();
        }

        for(int i = 0; i < k; i++) {
            int[] top = pq.poll();
            res[i][0] = top[0];
            res[i][1] = top[1];
        }

        return res;
    }
}
