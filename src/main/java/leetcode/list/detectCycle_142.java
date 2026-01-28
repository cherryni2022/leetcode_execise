package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 * https://leetcode.cn/problems/linked-list-cycle-ii/?envType=study-plan-v2&envId=top-100-liked
 */
public class detectCycle_142 {
    /*
    * 找入环的第一个结点
    * */
    public ListNode detectCycle(ListNode head) {
        if (head == null) return null;
        ListNode slow = head;
        ListNode fast = head;
        boolean hasCycle = false;
        while (slow != null && fast != null) {
            slow = slow.next;
            fast = fast.next;
            if (fast == null) {
              break;
            }

            fast = fast.next;
            if (slow == fast) {
             //有环
                hasCycle = true;
                break;
            }
        }
        if (hasCycle) {
            fast = head;
            while (fast != slow) {
                fast = fast.next;
                slow = slow.next;
            }
            return slow;
        } else return null;
    }

    public static void main(String[] args) {

    }
}
