class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int x : nums) {
            pq.add(Math.abs(x));

            if(pq.size() > 2) {
                pq.poll();
            }
        }
        int maxx=pq.peek();pq.poll();
        int sec_maxx=pq.peek();
        return 1l*maxx*sec_maxx*100000;
    }
}