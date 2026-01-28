package leetcode.sort.backtracing;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-19
 * https://leetcode.cn/problems/generate-parentheses/?envType=study-plan-v2&envId=top-100-liked
 * 22. 括号生成
 */
public class generateParenthesis_22 {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        return ans;
    }

    //基于括号对 递归
    public List<String> recur(int idx) {
        if (idx == 1) {
            List<String> ans = new ArrayList<>();
            ans.add("()");
            return ans;
        }

        List<String> last = recur(idx - 1);

        return last;
    }

    //基于暴力解法 回溯过程中判断是否有效
    public List<String> generateParenthesis2(int n) {
        List<String> ans = new ArrayList<String>();
        backtrack(ans, new StringBuilder(), 0, 0, n);
        return ans;
    }

    public void backtrack(List<String> ans, StringBuilder cur, int open, int close, int max) {
        if (cur.length() == max * 2) {
            ans.add(cur.toString());
            return;
        }
        if (open < max) {
            cur.append('(');
            backtrack(ans, cur, open + 1, close, max);
            cur.deleteCharAt(cur.length() - 1);
        }
        if (close < open) {
            cur.append(')');
            backtrack(ans, cur, open, close + 1, max);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

    public List<String> generateParenthesis1(int n) {
        List<String> combinations = new ArrayList<String>();
        generateAll(new char[2 * n], 0, combinations);
        return combinations;
    }

    //暴力解法: 枚举每个位置'(' 或 ')' 最后判断是否有效
    public void generateAll(char[] current, int pos, List<String> result) {
        if (pos == current.length) {
            if (valid(current)) {
                result.add(new String(current));
            }
        } else {
            current[pos] = '(';
            generateAll(current, pos + 1, result);
            current[pos] = ')';
            generateAll(current, pos + 1, result);
        }
    }

    public boolean valid(char[] current) {
        int balance = 0;
        for (char c: current) {
            if (c == '(') {
                ++balance;
            } else {
                --balance;
            }
            if (balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }

    public static void main(String[] args) {
        generateParenthesis_22 test = new generateParenthesis_22();

        List ans = test.generateParenthesis(10);
        System.out.println("ans:" + ans);
    }
}
