package leetcode.list;

import leetcode.interval.MergeSortedKList_023;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-14
 * https://leetcode.cn/problems/sort-list/?envType=study-plan-v2&envId=top-interview-150
 * 时间复杂度是 O(nlog⁡n) 的排序算法包括
 * 归并排序、堆排序和快速排序（快速排序的最差时间复杂度是O(n^2)
 * 其中最适合链表的排序算法是归并排序。
 *
 * 归并排序基于分治算法。最容易想到的实现方式是自顶向下的递归实现，考虑到递归调用的栈空间，
 * 自顶向下归并排序的空间复杂度是 O(log⁡n)。如果要达到 O(1) 的空间复杂度，则需要使用自底向上的实现方式。
 *
 * 方法一：自顶向下归并排序
 * 对链表自顶向下归并排序的过程如下。
 *
 * 1、找到链表的中点，以中点为分界，将链表拆分成两个子链表。寻找链表的中点可以使用快慢指针的做法，快指针每次移动 222 步，慢指针每次移动 111
 * 步，当快指针到达链表末尾时，慢指针指向的链表节点即为链表的中点。
 *
 * 2、对两个子链表分别排序。
 *
 * 3、将两个排序后的子链表合并，得到完整的排序后的链表。
 * 可以使用「21. 合并两个有序链表」的做法，将两个有序的子链表进行合并。
 */
public class sortList_148 {

    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode sortList(ListNode head) {
        //todo ? 第一次调用为什么tail=null
        return sortListRecur(head, null);
    }

    public ListNode sortListRecur(ListNode head, ListNode tail) {
        if (head == null) {
            return head;
        }
        //只剩一个node了
        if (head.next == tail) {
            head.next = null;
            return head;
        }

        //快慢指针 找到中间点
        ListNode slow = head, fast = head;
        while (fast != tail) {
            slow = slow.next;
            fast = fast.next;
            if (fast != tail) {
                fast = fast.next;
            }
        }

        ListNode mid = slow;
        ListNode list1 = sortListRecur(head, mid);
        ListNode list2 = sortListRecur(mid, tail);
        ListNode sorted = merge(list1, list2);
        return sorted;
    }

    public ListNode merge(ListNode head1, ListNode head2) {
        ListNode dummyHead = new ListNode(0);
        ListNode temp = dummyHead, temp1 = head1, temp2 = head2;
        while (temp1 != null && temp2 != null) {
            if (temp1.val <= temp2.val) {
                temp.next = temp1;
                temp1 = temp1.next;
            } else {
                temp.next = temp2;
                temp2 = temp2.next;
            }
            temp = temp.next;
        }
        if (temp1 != null) {
            temp.next = temp1;
        } else if (temp2 != null) {
            temp.next = temp2;
        }
        return dummyHead.next;
    }

}
