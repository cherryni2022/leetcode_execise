package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 */
public class mergeTwoLists_21 {

    /*public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;
        ListNode p1 = list1;
        ListNode p2 = list2;
        ListNode ans = p1.val <= p2.val ? p1 : p2;
        System.out.println("ans head:" + ans.val);
        ListNode tmp;
        while (p1 != null && p2 != null) {
            if (p1.val <= p2.val) {
                tmp = p1.next;
                p1.next = p2;
                p1 = tmp;
            } else {
                tmp = p2.next;
                p2.next = p1;
                p2 = tmp;
            }
        }

        return ans;
    }*/

    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode prehead = new ListNode(-1);

        ListNode prev = prehead;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                prev.next = l1;
                l1 = l1.next;
            } else {
                prev.next = l2;
                l2 = l2.next;
            }
            prev = prev.next;
        }

        // 合并后 l1 和 l2 最多只有一个还未被合并完，我们直接将链表末尾指向未合并完的链表即可
        prev.next = l1 == null ? l2 : l1;

        return prehead.next;
    }

    /*
    * https://leetcode.cn/problems/add-two-numbers/?envType=study-plan-v2&envId=top-100-liked
    * */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode ans = new ListNode(-1);
        ListNode pre = ans;
        ListNode p = l1;
        ListNode q = l2;
        int lastVal = 0;
        while (p != null && q != null) {
            int curval = p.val + q.val + lastVal;
            System.out.println("p.val:" + p.val + ", q.val" + q.val
                    + ",curval:" + (p.val+q.val) +
                    ", lastVal:" +
                    lastVal + "," +
                    "totalcurrVal:" + curval + ", currNode.val:" + curval % 10 + ",toLstVal:" + curval / 10);
            ListNode tmp = new ListNode(curval % 10);
            pre.next = tmp;
            pre = pre.next;
            lastVal = curval / 10;
            p = p.next;
            q = q.next;
        }
        if (p == null && q == null) {
          if (lastVal > 0) {
              ListNode tmp = new ListNode(lastVal);
              pre.next = tmp;
          }
        } else if (p == null) {
            while (q != null) {
                int curval = q.val + lastVal;
                ListNode tmp = new ListNode(curval % 10);
                pre.next = tmp;
                pre = pre.next;
                lastVal = curval / 10;
                q = q.next;
            }
            if (lastVal > 0) {
                ListNode tmp = new ListNode(lastVal);
                pre.next = tmp;
            }
        } else {
            while (p != null) {
                int curval = p.val + lastVal;
                ListNode tmp = new ListNode(curval % 10);
                pre.next = tmp;
                pre = pre.next;
                lastVal = curval / 10;
                p = p.next;
            }
            if (lastVal > 0) {
                ListNode tmp = new ListNode(lastVal);
                pre.next = tmp;
            }
        }

        return ans.next;
    }

    public static void main(String[] args) {
        int[] list1 = {2,4,3};
        int[] list2 = {5,6,4};
        ListNode l1 = new ListNode(list1[0]);
        ListNode p = l1;
        for (int i = 1; i < list1.length; i++) {
            ListNode tmp = new ListNode(list1[i]);
            p.next = tmp;
            p = p.next;
        }

        ListNode l2 = new ListNode(list2[0]);
        p = l2;
        for (int i = 1; i < list2.length; i++) {
            ListNode tmp = new ListNode(list2[i]);
            p.next = tmp;
            p = p.next;
        }

        p = l1;
        while (p != null) {
            System.out.println("l1:" + p.val);
            p = p.next;
        }
        p = l2;
        while (p != null) {
            System.out.println("l2:" + p.val);
            p = p.next;
        }
        mergeTwoLists_21 test = new mergeTwoLists_21();
        ListNode ans = test.addTwoNumbers(l1, l2);
        p = ans;
        while (p != null) {
            System.out.println("ans.val:" + p.val);
            p = p.next;
        }

    }
}
