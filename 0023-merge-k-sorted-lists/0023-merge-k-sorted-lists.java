
import java.util.*;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        for (int i = 0; i < lists.length; i++) {

            ListNode tempHead = lists[i];

            while (tempHead != null) {
                pq.add(tempHead);
                tempHead = tempHead.next;
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode ans = dummy;

        while (!pq.isEmpty()) {

            ListNode node = pq.remove();

            dummy.next = node;
            dummy = dummy.next;
        }

        dummy.next = null;

        return ans.next;
    }
}
