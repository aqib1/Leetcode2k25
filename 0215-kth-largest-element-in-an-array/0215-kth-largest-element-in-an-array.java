class Solution {

    // Time complexity O(nLogK) where n is numbers from nums, and k are top k values.
    // Space complexity O(K)
    public int findKthLargest(int[] nums, int k) {
        if (Objects.isNull(nums) || nums.length == 0)
            throw new IllegalArgumentException();
        var minHeap = new PriorityQueue<Integer>(k);
        for (int num : nums) {
            if (minHeap.isEmpty() || --k > 0) {
                minHeap.offer(num);
            } else if (num > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(num);
            }
        }
        return minHeap.isEmpty() ? -1 : minHeap.poll();
    }
}