package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-10-21
 * https://leetcode.cn/problems/is-subsequence/?envType=study-plan-v2&envId=top-interview-150
 * 392. 判断子序列
 * 给定字符串 s 和 t ，判断 s 是否为 t 的子序列。
 *
 * 字符串的一个子序列是原始字符串删除一些（也可以不删除）字符而不改变剩余字符相对位置形成的新字符串。（例如，"ace"是"abcde"的一个子序列，而"aec"不是）。
 *
 * 进阶：
 *
 * 如果有大量输入的 S，称作 S1, S2, ... , Sk 其中 k >= 10亿，你需要依次检查它们是否为 T 的子序列。在这种情况下，你会怎样改变代码？
 */
public class isSubsequence_392 {

    public boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        int slen = s.length();
        int tlen = t.length();
        while (i < slen && j < tlen) {
            char sch = s.charAt(i);
            char tch = t.charAt(j);
            if (sch == tch) {
                i++;
                j++;
            } else {
                j++;
            }
        }
        if (i == slen)
            return true;

        return false;
    }
}
