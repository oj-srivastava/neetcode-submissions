class KthLargest {
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    int hsize = 0;
    public KthLargest(int k, int[] nums) {
        hsize = k;
        for(int i=0;i<nums.length;i++){
            add(nums[i]);
        }
    }
    
    public int add(int val) {
        if (heap.isEmpty() || heap.size()<hsize) {
            heap.offer(val);
        } else if(heap.peek()<val){
            heap.poll();
            heap.offer(val);
        } 
        return heap.peek();
    }
}
