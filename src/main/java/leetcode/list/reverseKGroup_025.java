package leetcode.list;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-14
 */
// 25. K 个一组翻转链表


public class reverseKGroup_025 {


    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode newHead = null;
        //第一组特殊处理,因为需要找到新的头结点
        ListNode groupStart = head;
        ListNode groupEndNode = GetKGroupEnd(groupStart,k);
        if (groupEndNode == null) {
            //如果不够一个k组 还是返回原来的链表head不变
            return head;

        }
        newHead = groupEndNode;
        //reverse 第一个group, 此时groupStart是这个group的结尾且已经指向下一个group的头
        reverseGroup(groupStart, groupEndNode);
        ListNode lastTeamEnd = groupStart;
        while (lastTeamEnd.next != null) {
            groupStart = lastTeamEnd.next;
            groupEndNode = GetKGroupEnd(groupStart, k);
            if (groupEndNode == null)
                return newHead;
            reverseGroup(groupStart, groupEndNode);
            lastTeamEnd.next = groupEndNode;
            //继续下一组
            lastTeamEnd = groupStart;
        }


        return newHead;
    }

    //以start 开始 k个一组 得到groupEnd 结点,如果不够k个则返回null
    public ListNode GetKGroupEnd(ListNode start, int k) {
        ListNode curr = start;
        while (curr != null && --k > 0) {
            curr = curr.next;
        }
        return curr;
    }

    // s -> a -> b -> c -> e -> 下一组的开始节点
    // 上面的链表通过如下的reverse方法调整成 : e -> c -> b -> a -> s -> 下一组的开始节点
    public void reverseGroup(ListNode start, ListNode end) {
        //下一组的开始结点
        ListNode nextGroupStart = end.next;

        ListNode pre = null;
        ListNode curr = start;
        ListNode next = null;
        //curr 要走到之前的end
        while (curr != nextGroupStart) {
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }
        start.next = nextGroupStart;
    }

    public static void main(String[] args) {

    }
}
