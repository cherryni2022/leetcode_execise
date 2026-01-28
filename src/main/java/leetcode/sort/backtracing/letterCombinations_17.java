package leetcode.sort.backtracing;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-18
 * https://leetcode.cn/problems/letter-combinations-of-a-phone-number/?envType=study-plan-v2&envId=top-100-liked
 * 17. 电话号码的字母组合
 */
public class letterCombinations_17 {

    HashMap<Character, String> digitMap = new HashMap<>();

    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return ans;
        }

        digitMap.put('2', "abc");
        digitMap.put('3', "def");
        digitMap.put('4', "ghi");
        digitMap.put('5', "jkl");
        digitMap.put('6', "mno");
        digitMap.put('7', "pqrs");
        digitMap.put('8', "tuv");
        digitMap.put('9', "wxyz");
        char[] digitArr = digits.toCharArray();
        StringBuffer sb = new StringBuffer();
        recur(digitArr, 0, sb, ans);
        return ans;
    }

    public void recur(char[] digits, int index, StringBuffer sb, List<String> ans) {
        if (index >= digits.length) {
            //结算
            ans.add(sb.toString());
            return;
        }
        String str = digitMap.get(digits[index]);
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            recur(digits, index+1, sb, ans);
            sb.deleteCharAt(sb.length()-1);
        }

    }

    public static void main(String[] args) {
        letterCombinations_17 test = new letterCombinations_17();
        String digits = "23";

        List<String> ans = test.letterCombinations(digits);
        System.out.println("ans:" + ans);
    }

}
