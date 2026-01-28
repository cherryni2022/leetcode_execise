package leetcode.list;

import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 * https://leetcode.cn/problems/linked-list-cycle/?envType=study-plan-v2&envId=top-100-liked
 */
public class hasCycle_141 {

    //思路：快慢指针
    public boolean hasCycle(ListNode head) {
        if (head == null) return false;
        ListNode slow = head;
        ListNode fast = head;
        while (slow != null && fast != null) {
            slow = slow.next;
            fast = fast.next;
            if (fast == null)
                return false;

            fast = fast.next;
            if (slow == fast)
                return true;
        }
        return false;
    }

}
