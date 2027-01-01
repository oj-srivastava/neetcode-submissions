class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        this.minHeap = new PriorityQueue<>();
        this.maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        if(!minHeap.isEmpty() && num < minHeap.peek()){
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }
        if (Math.abs(maxHeap.size() - minHeap.size()) > 1){
            if(maxHeap.size() > minHeap.size()){
                int n = maxHeap.poll();
                minHeap.offer(n);
            } else {
                int n = minHeap.poll();
                maxHeap.offer(n);
            }
        }
    }
    
    public double findMedian() {
        if(maxHeap.size()==minHeap.size()){
            return (maxHeap.peek()+minHeap.peek())/2.0;
        } else {
            if(maxHeap.size()>minHeap.size()){
                return maxHeap.peek();
            } else {
                return minHeap.peek();
            }
        }
    }
}
