package leetcode.list;

import org.w3c.dom.ls.LSException;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-07-12
 * https://leetcode.cn/problems/reverse-linked-list-ii/description/
 *
 */
public class reverseBetween_92 {

    //思路二:只遍历一遍的方法
    /*
    * 下面我们具体解释如何实现。使用三个指针变量 pre、curr、next 来记录反转的过程中需要的变量，它们的意义如下：
    * curr：指向待反转区域的第一个节点 left；
    * next：永远指向 curr 的下一个节点，循环过程中，curr 变化以后 next 会变化；
    * pre：永远指向待反转区域的第一个节点 left 的前一个节点，在循环过程中不变。
    * */
    public ListNode reverseBetween1(ListNode head, int left, int right) {
        // 因为头节点有可能发生变化，使用虚拟头节点可以避免复杂的分类讨论
        ListNode dummyNode = new ListNode(-1);
        dummyNode.next = head;
        ListNode pre = dummyNode;
        //第一步:找left的pre,从虚拟头结点走left-1步到left的pre
        for (int i = 0; i < left -1; i++) {
            pre = pre.next;
        }

        //即left指向的结点
        ListNode curr = pre.next;
        ListNode next = null;
        for (int i = 0; i < right - left; i++) {
            next = curr.next;

            //将next插入到pre 后
            curr.next = next.next;
            //todo, 这句要注意 不是next.next=curr
            next.next = pre.next;
            pre.next = next;
        }
        return dummyNode.next;
    }

    /*
    * 第 1 步：先将待反转的区域反转；
    * 第 2 步：把 pre 的 next 指针指向反转以后的链表头节点，
    * 把反转以后的链表的尾节点的 next 指针指向 succ。
    * */
    public ListNode reverseBetween(ListNode head, int left, int right) {

        // 因为头节点有可能发生变化，使用虚拟头节点可以避免复杂的分类讨论
        ListNode dummyNode = new ListNode(-1);
        dummyNode.next = head;
        ListNode pre = dummyNode;
        //第一步:找left的pre,从虚拟头结点走left-1步到left的pre
        for (int i = 0; i < left -1; i++) {
            pre = pre.next;
        }

        //第二步:找right的succ(next), 从leftPre 走right-left+1 步到right
        ListNode rightNode = pre;
        for (int i = 0; i < right - left + 1; i++) {
            rightNode = rightNode.next;
        }
        //第三步:切断 从left 到 right的子链
        ListNode leftNode = pre.next;
        ListNode rightPost = rightNode.next;

        pre.next = null;
        rightNode.next = null;
        //第4步: 反转链表
        ListNode reverseHead = reverseList(leftNode);

        //第五步：接回到原来的链表中
        pre.next = rightNode;
        leftNode.next = rightPost;

        return dummyNode.next;
    }


    //反转链表206 https://leetcode.cn/problems/reverse-linked-list/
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

    private void reverseLinkedList2(ListNode head) {
        // 也可以使用递归反转一个链表
        ListNode pre = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
    }

}
