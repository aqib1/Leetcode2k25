/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode res = new ListNode();
        var minHeap = new PriorityQueue<ListNode>(
                Comparator.comparingInt(l -> l.val)
        );

        for(var li: lists)
            if(li != null)
                minHeap.offer(li);

        var ptr = res;
        while (!minHeap.isEmpty()) {
            var node = minHeap.poll();
            ptr.next = node;
            ptr = ptr.next;
            if(node.next != null)
                minHeap.offer(node.next);
        }

        return res.next;
    }
}