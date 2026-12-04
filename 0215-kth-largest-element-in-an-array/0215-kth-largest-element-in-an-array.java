class Solution {
    public int findKthLargest(int[] nums, int k) {
        var minHeap = new PriorityQueue<Integer>();
        for (int i : nums) {
            if (k-- > 0)
                minHeap.offer(i); // 2, 3, 5
            else if (!minHeap.isEmpty() && i > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(i);
            }
        }
        return minHeap.isEmpty() ? Integer.MIN_VALUE : minHeap.poll();
    }
}