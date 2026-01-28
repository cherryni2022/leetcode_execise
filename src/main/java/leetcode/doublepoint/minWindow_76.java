package leetcode.doublepoint;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-21
 * https://leetcode.cn/problems/minimum-window-substring/
 * 76. 最小覆盖子串
 */
public class minWindow_76 {
    public String minWindow(String s, String t) {
        String ans = "";
        if (s.length() < t.length()) return ans;
        //双指针 滑动窗口
        int sLen = s.length();
        int tLen = t.length();
        int minSubLen = Integer.MAX_VALUE;
        int minSubStart = 0;
        int[] tStrCnt = new int[256];
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        //统计t中字符出现的次数
        for (int i = 0; i < tLen; i++) {
            tStrCnt[tChar[i]]--;
        }
        int debet = tLen;

        int start = 0, end = 0;
        //1、start 不动, end++ 先找一个符合条件的子串
        //2、再start++, 看能否缩小区间
        //3、start == end时 可以再找下一个符合条件的子串
        while (end < sLen) {
            //s中的字符 t中可能没有 是否要考虑
            //正数表示多给的，负数表示欠债
            if (tStrCnt[sChar[end]]++ < 0) {
                debet--;
            }

            //已经找到一个符合的子串, start++ 缩区间
            if (debet == 0) {
                while (tStrCnt[sChar[start]] > 0) {
                    tStrCnt[sChar[start++]]--;
                }
                int currLen = end - start + 1;
                minSubLen = currLen < minSubLen ? currLen : minSubLen;
                minSubStart = start;
            }
            end++;
        }

        return minSubLen == Integer.MAX_VALUE ? "" : s.substring(minSubStart, minSubStart + minSubLen);
    }

    public static void main(String[] args) {
        minWindow_76 test = new minWindow_76();
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String ans = test.minWindow(s, t);
        System.out.println("ans:" + ans);
    }
}
