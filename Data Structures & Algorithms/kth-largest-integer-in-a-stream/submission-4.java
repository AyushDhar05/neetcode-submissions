class KthLargest {
    private PriorityQueue<Integer> minPq;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minPq = new PriorityQueue<>();

        for (int n: nums) {
            minPq.offer(n);
            if (minPq.size() > k) minPq.poll();    
        }    
    }
    
    public int add(int val) {
        minPq.offer(val);
        if (minPq.size() > k) minPq.poll(); 
        return minPq.peek();
    }
}
