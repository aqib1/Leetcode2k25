class Solution {
    // Time complexity O(nLogn)
    // Space complexity O(n)
    public int[] topKFrequent(int[] nums, int k) {
         var maxHeap = new PriorityQueue<Map.Entry<Integer, Integer>>(
                (a, b) -> Integer.compare(b.getValue(), a.getValue())
        );

        var valuesCount = new HashMap<Integer, Integer>();
        for(int num: nums) {
            if(valuesCount.containsKey(num)) {
                valuesCount.put(num, valuesCount.get(num) + 1);
            } else {
                valuesCount.put(num, 1);
            }
        }

        for(var entry: valuesCount.entrySet())
            maxHeap.offer(entry);

        int[] response = new int[k];
        int i = 0;
        while (k-- > 0 && !maxHeap.isEmpty()) {
            response[i++] = maxHeap.poll().getKey();
        }
        return response;
    }
}