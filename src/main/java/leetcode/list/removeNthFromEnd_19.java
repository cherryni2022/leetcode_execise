package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-12
 *
 * https://leetcode.cn/problems/remove-nth-node-from-end-of-list/description/
 *
 * 思路:两个指针slow,fast, fast先出发n步, 然后slow和fast一起走,fast到尾部时停止
 *
 * 另外有slow的 preNode
 */
public class removeNthFromEnd_19 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode pre = dummy;
        ListNode slow = dummy;
        ListNode fast = dummy;

        //如果链表长度<n 则不会删除任何结点
        for (int i = 0; i < n; i++) {
            if (fast != null)
                fast = fast.next;
            else
                return head;
        }

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        ListNode toDelete = slow.next;
        slow.next = toDelete.next;
        toDelete.next = null;

        return dummy.next;
    }

}
