class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        // 1. Empty input → nothing to merge
        if (lists == null || lists.length == 0) {
            return null;
        }

        // 2. Min-heap of ListNode, ordered by node.val (smallest on top)
        PriorityQueue<ListNode> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // 3. Put the first node of every non-empty list into the heap
        for (ListNode head : lists) {
            if (head != null) {
                heap.add(head);
            }
        }

        // 4. Dummy node + tail pointer to build the output list in O(1) per append
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        // 5. Repeatedly pull the smallest front node and attach it
        while (!heap.isEmpty()) {
            ListNode smallest = heap.poll();   // shortest front student
            tail.next = smallest;              // attach to output
            tail = smallest;                   // tail is now the last node

            // that row's next student steps up
            if (smallest.next != null) {
                heap.add(smallest.next);
            }
        }

        // 6. dummy.next is the real start of the merged list
        return dummy.next;
    }
}