package leetcode.kmp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-01-27
 *
 * KMP算法模版
 * https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 */
public class kmp_base {

    public static int strStr(String haystack, String needle) {
        return kmp(haystack.toCharArray(), needle.toCharArray());
    }


    public static int kmp(char[] s1, char[] s2) {
        // s1中当前比对的位置是i
        // s2中当前比对的位置是j
        int n = s1.length, m = s2.length, i = 0, j = 0;

        //生成s2的next数组
        int[] next = nextArray(s2);
        while (i < n && j < m) {
            if (s1[i] == s2[j]) {
                i++;
                j++;
            } else if (j == 0) {
                i++;
            } else {
                j = next[j];
            }
        }

        //返回s1中匹配s2的起点位置
        return j == m ? i - j : -1;
    }

    /*
     * next数组的含义:next[k]表示 0~k-1 字符串中前缀串和后缀串最大匹配长度(排除整个0~k-1的情况)
     * eg: s2 = " a a b a a b c a a b a a b t"
     * next[] = {-1,0,1,0,1,2,3,0,1,2,3,4,5,6}
     * */
    public static int[] nextArray(char[] s2) {
        if (s2.length == 1) {
            return new int[] {-1};
        }
        int[] next = new int[s2.length];
        next[0] = -1;
        next[1] = 0;
        int i = 2;
        int cn = 0;
        //i 表示要当前要求的next值的位置
        //cn表示当前要和前一个字符比对的下标
        while (i < s2.length) {
            //next[0 ~ i-1]都已经计算出来了
            if (s2[i-1] == s2[cn]) {
                next[i++] = ++cn;
            } else if (cn > 0 ) {
                //cn 还未到0
                cn = next[cn];
            } else {
                next[i++] = 0;
            }
        }

        return next;
    }

    public static void main(String[] args) {

    }
}
