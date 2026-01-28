package leetcode.list;

import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 * https://leetcode.cn/problems/palindrome-linked-list/?envType=study-plan-v2&envId=top-100-liked
 */
public class isPalindrome_234 {

    /*
    * 思路1：对称性问题利用stack判断
    * 思路2：快慢指针 实现空间复制度O(n)
    * */
    public boolean isPalindrome(ListNode head) {
        ListNode curr = head;
        if (head == null || head.next == null) {
            return true;
        }
        int total = 0;
        while (curr != null) {
            total++;
            curr = curr.next;
        }
        int mid = total / 2;
        System.out.println("total:" + total + ", total/2:" + mid);
        Stack<Integer> stack = new Stack<>();
        curr = head;
        int cnt = 0;
        while (curr != null) {
            cnt++;
            if (cnt <= mid) {
                stack.push(curr.val);
            } else {
                if (!(total % 2 == 1 && cnt == mid+1)) {
                    int v = stack.pop();

                    if (curr.val != v) {
                        return false;
                    }
                }
            }
            curr = curr.next;
        }
        return true;
    }

    public static void main(String[] args) {
        //int[] listv = {1,2,2,1};
        int[] listv = {1, 0, 1};
        ListNode head = new ListNode(listv[0]);
        ListNode p = head;
        for (int i = 1; i < listv.length; i++) {
            ListNode tmp = new ListNode(listv[i]);
            p.next = tmp;
            p = tmp;
        }
        isPalindrome_234 test = new isPalindrome_234();
        boolean ans = test.isPalindrome(head);
        System.out.println("ans:" + ans);
    }
}
