package leetcode.dp;

import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-13
 * https://leetcode.cn/problems/longest-valid-parentheses/?envType=study-plan-v2&envId=top-100-liked
 * 32. 最长有效括号
 */
public class longestValidParentheses_32 {
    //dp思路
    /*
    * dp[i] 表示以下标i字符结尾的最长有效括号的长度。
    * 我们将 dp 数组全部初始化为0 。显然有效的子串一定以 ‘)’ 结尾，
    * 因此我们可以知道以'(' 结尾的子串对应的 dp 0,
    * 我们只需要求解')' 在 dp数组中对应位置的值。
    * 我们从前往后遍历字符串求解 dp 值，我们每两个字符检查一次：
    * 1、s[i]=‘)’ 且 s[i−1]=‘(’,也就是字符串形如 “……()”，我们可以推出：
    * dp[i]=dp[i−2]+2
    * 2、s[i]=‘)’ 且 s[i−1]=‘)’,也就是字符串形如 “……))”，我们可以推出
    * 如果 s[i−dp[i−1]−1]=‘(’’，那么dp[i]=dp[i−1]+dp[i−dp[i−1]−2]+2
    * */
    public int longestValidParentheses(String s) {
        int ans = 0;
        char[] str = s.toCharArray();
        int[] dp = new int[s.length()];
        for (int i = 1; i < s.length(); i++) {
            if (str[i] == ')' && str[i-1] == '(') {
                dp[i] = 2;
                if (i - 2 >=0) dp[i] += dp[i - 2];
            } else if (str[i] == ')' && str[i-1] == ')') {
                if (i - dp[i - 1] -1 >=0 && str[i - dp[i - 1] -1] == '(') {
                    dp[i] = dp[i - 1] + 2;
                    if (i - dp[i-1] - 2 >= 0) {
                        dp[i] += dp[i - dp[i-1] - 2];
                    }
                }
            }
        }

        for (int i = 0; i < dp.length; i++) {
            if (dp[i] > ans) ans = dp[i];
        }
        return ans;
    }

    //利用stack思路
    public int longestValidParentheses1(String s) {
        int ans = 0;
        Stack<Character> stack = new Stack<>();

        return ans;
    }

    public int longestValidParentheses2(String s) {
        int ans = 0;


        return ans;
    }

    //以index结尾的最长有效子串
    public int process(char[] str, int index) {
        //剩一个字符 无效
        if (index < 0) {
            return 0;
        }
        if (str[index] == '(')
            return 0;
        if (index > 0 && str[index-1] == ')') {
            return 2 + process(str, index - 2);
        }

        return 0;

    }

    public static void main(String[] args) {
        longestValidParentheses_32 test = new longestValidParentheses_32();
        String str = ")()())";
        int ans = test.longestValidParentheses(str);
        System.out.println("ans:" + ans);
    }
}
