public class _42 {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        current.next = list1 != null ? list1 : list2;
        return dummy.next;
    }

    public static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val + (head.next != null ? "," : ""));
            head = head.next;
        }
        System.out.println("]");
    }

    public static ListNode buildList(int[] vals) {
        if (vals.length == 0)
            return null;
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : vals) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode l1 = buildList(new int[] {1, 2, 4});
        ListNode l2 = buildList(new int[] {1, 3, 4});
        printList(mergeTwoLists(l1, l2));

        ListNode l3 = buildList(new int[] {});
        ListNode l4 = buildList(new int[] {});
        printList(mergeTwoLists(l3, l4));

        ListNode l5 = buildList(new int[] {});
        ListNode l6 = buildList(new int[] {0});
        printList(mergeTwoLists(l5, l6));
    }
}
/**
 * Name: Mohd Tabish Khan Roll: ID: 202310101150006 Course: B.Tech CSE (DS+AI) - Group 61, 62
 */
