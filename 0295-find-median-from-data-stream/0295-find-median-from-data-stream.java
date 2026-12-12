class MedianFinder {

    // Space complexity O(n) 
    private final Queue<Integer> minHeap;
    private final Queue<Integer> maxHeap;

    public MedianFinder() {
        this.minHeap = new PriorityQueue<>();
        this.maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    // Time complexity OLog(n)
    public void addNum(int num) {
        this.maxHeap.offer(num);
        this.minHeap.offer(this.maxHeap.poll());
        if(minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    // Time complexity O(1)
    public double findMedian() {
        if(!minHeap.isEmpty() && minHeap.size() == maxHeap.size()) {
            return (minHeap.peek() + maxHeap.peek()) / 2.0;
        } else {
            if(minHeap.size() > maxHeap.size()) {
                return minHeap.peek();
            } else if(maxHeap.size() > minHeap.size()) {
                return maxHeap.peek();
            }
        }
        return -1;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */