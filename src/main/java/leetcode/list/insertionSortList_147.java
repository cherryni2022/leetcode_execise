package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-14
 * https://leetcode.cn/problems/insertion-sort-list/
 *
 */
public class insertionSortList_147 {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode insertionSortList(ListNode head) {
        //为空或只有一个node 返回head
        if (head == null || head.next == null) {
            return head;
        }

        ListNode lastSorted = head;
        ListNode processing = head.next;
        //nextProcess可能为空
        ListNode nextProcess = processing.next;
        while (processing != null) {
            //head~pre 是已有序状态, processing > pre说明保持有序,继续处理下一个
            if (processing.val >= lastSorted.val) {
                lastSorted = processing;
                processing = processing.next;
                //nextProcess = processing != null ? processing.next : null;
            } else {
                //processing.val < lastSorted.val 即< 前面一段有序list的最后一个node

                nextProcess = processing.next;
                lastSorted.next = processing.next;

                //<head insert 到最前面
                if (processing.val < head.val) {
                    processing.next = head;
                    head = processing;
                } else {
                    ListNode prev = head;
                    ListNode curr = prev.next;
                    while(curr.val <= processing.val && curr != lastSorted) {
                        prev = curr;
                        curr = curr.next;
                    }

                    processing.next = curr;
                    prev.next = processing;
                }

                //将当前processing node 插入到前面有序的list中
                //insertNodeInorder(head, lastSorted, processing);
                processing = nextProcess;
            }
        }

        return head;
    }

    public void insertNodeInorder(ListNode head, ListNode inorder_end,
            ListNode insertNode) {

        //<head insert 到最前面
        if (insertNode.val < head.val) {
            insertNode.next = head;
            head = insertNode;
            return;
        }
        ListNode prev = head;
        ListNode curr = prev.next;
        while(curr.val < insertNode.val && curr != inorder_end) {
            prev = curr;
            curr = curr.next;
        }

        insertNode.next = curr;
        prev.next = insertNode;
    }

    public static void main(String[] args) {
        insertionSortList_147 test = new insertionSortList_147();
        int[] a = {4,2,1,3};

    }
}
