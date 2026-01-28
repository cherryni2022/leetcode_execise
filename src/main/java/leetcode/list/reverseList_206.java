package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 * https://leetcode.cn/problems/reverse-linked-list/?envType=study-plan-v2&envId=top-100-liked
 */
public class reverseList_206 {

    public ListNode reverseList(ListNode head) {
        if (head == null) return null;
        ListNode p = head;
        ListNode q = p.next;
        p.next = null;
        while (q != null) {
            ListNode tmp = q.next;
            q.next = p;
            p = q;
            q = tmp;
        }
        return p;
    }
}
