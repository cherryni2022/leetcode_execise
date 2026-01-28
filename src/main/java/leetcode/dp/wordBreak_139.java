package leetcode.dp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-11
 * https://leetcode.cn/problems/word-break/?envType=study-plan-v2&envId=top-100-liked
 * 139. 单词拆分
 * s = "leetcode", wordDict = ["leet", "code"]
 * s 是否能由 dict中字符串拼接, 也类似与 322. 零钱兑换
 */
public class wordBreak_139 {
    public boolean wordBreak(String s, List<String> wordDict) {

        HashSet<String> dict = new HashSet<>(wordDict);
        int slen = s.length();
        boolean[] dp = new boolean[slen + 1];
        dp[0] = true;

        //字符串长度
        for (int i = 1; i <= slen; i++) {
            for (int j = 0; j < i; j++) {
                //前i长的str 要考虑 所有 j = 0~i-1 长度substr 合法 且 substr(j,i-1)在dict
                if (dp[j] && dict.contains(s.substring(j, i)))
                    dp[i] = true;
            }

        }
        return dp[slen];
    }

    public static void main(String[] args) {
        wordBreak_139 test = new wordBreak_139();
        String s = "applepenapple";
        List<String> dict = new ArrayList<>();
        dict.add("apple");
        dict.add("pen");
        test.wordBreak(s, dict);
    }
}
