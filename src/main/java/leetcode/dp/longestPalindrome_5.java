package leetcode.dp;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/longest-palindromic-substring/?envType=study-plan-v2&envId=top-100-liked
 * 5. 最长回文子串
 */
public class longestPalindrome_5 {

    /*
    * 思路1: s 逆序生成 s2, 求s与s2之前的最长子序列(已经做过)
    * 思路2: 区间dp直接解决回文问题
    *
    * 注意这题是最长回文子串,不是子序列
    * 最长回文子序列是要区间dp法构造
    * */
    public String longestPalindrome(String s) {
        int len = s.length();
        if (len < 2) {
            return s;
        }
        int maxLen = 1;
        int begin = 0;

        //dp[i][j]表示 s[i~j] 的最长回文,只有i<=j 有效
        boolean[][] dp = new boolean[len][len];
        for (int i = 0; i < len; i++) {
            dp[i][i] = true;
        }
        //dp[i][j] = dp[i+1][j-1] && s[i]==s[j]
        //每个格子依赖其左下方的格子
        //即需要按斜线填
        char[] charArray = s.toCharArray();
        for (int L = 2; L <= len; L++) {
            for (int i = 0; i < len; i++) {
                int j = i + L -1;
                if (j >= len) {
                    break;
                }
                if (charArray[i] != charArray[j]) {
                    dp[i][j] = false;
                } else {
                    if (j - i <= 2) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                }

                // 只要 dp[i][L] == true 成立，就表示子串 s[i..L] 是回文，此时记录回文长度和起始位置
                if (dp[i][j] && j - i + 1 > maxLen) {
                    maxLen = j - i + 1;
                    begin = i;
                }

            }
        }

        return s.substring(begin, begin + maxLen);
    }

    //「边界情况」对应的子串实际上就是我们「扩展」出的回文串的「回文中心」。
    // 方法二的本质即为：我们枚举所有的「回文中心」并尝试「扩展」，直到无法扩展为止
    public String longestPalindrome2(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    public int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            --left;
            ++right;
        }
        return right - left - 1;
    }


    public int recur(String str, int l, int r) {
        return 0;
    }
    // 这种解法有问题 以index结尾的最长回文子串的长度
    /*public int recur(char[] str, int index) {
        if (index == 0)
            return 1;
        int ret = recur(str, index - 1);
        //构成回文有两种情况:
        // 1、egabcb, index=5, 考虑b与 index=3的b相等,则以b结尾的回文长度3
        // 2、egabcc, index=5, 考虑c与 index=4的c相等,则以c结尾的回文长度2
        int ans = 1;
        if (ret == 1) {
            if (index - 1 >= 0 && str[index] == str[index - 1]) ans = 2;
            if (index - 2 >= 0 && str[index] == str[index - 2]) ans = 3;
        } else {
            if (index - ret - 1 >= 0 && str[index] == str[index - ret - 1])
                ans = ret + 2;
        }
        return ans;
    }*/


    public static void main(String[] args) {
        longestPalindrome_5 test = new longestPalindrome_5();
        String str = "";
        String ans = test.longestPalindrome(str);
        System.out.println("ans:" + ans);
    }
}
