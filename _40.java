/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
public class _40 {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static ListNode buildListWithCycle(int[] vals, int pos) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        ListNode cycleNode = null;
        for (int i = 0; i < vals.length; i++) {
            current.next = new ListNode(vals[i]);
            current = current.next;
            if (i == pos)
                cycleNode = current;
        }
        if (cycleNode != null) {
            current.next = cycleNode;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(buildListWithCycle(new int[] {3, 2, 0, -4}, 1)));
        System.out.println(hasCycle(buildListWithCycle(new int[] {1, 2}, 0)));
        System.out.println(hasCycle(buildListWithCycle(new int[] {1}, -1)));
    }
}
