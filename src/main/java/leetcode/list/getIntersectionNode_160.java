package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 */
public class getIntersectionNode_160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        int alen = 0;
        int blen = 0;
        ListNode currA = headA;
        while (currA.next != null) {
            currA = currA.next;
            alen++;
        }
        ListNode currB = headB;
        while (currB.next != null) {
            currB = currB.next;
            blen++;
        }
        if (!currA.equals(currB)) {
            return null;
        } else {
            int diff = Math.abs(alen - blen);
            ListNode preNode = alen - blen > 0 ? headA : headB;
            ListNode postNode = alen - blen > 0 ? headB : headA;
            while (diff > 0) {
                preNode = preNode.next;
                diff--;
            }
            while (preNode != postNode) {
                preNode = preNode.next;
                postNode = postNode.next;
            }
            return preNode;
        }
    }

}
