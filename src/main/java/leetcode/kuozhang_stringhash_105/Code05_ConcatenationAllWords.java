package leetcode.kuozhang_stringhash_105;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-04
 *
 * // 串联所有单词的子串
 * // 给定一个字符串s和一个字符串数组words
 * // words中所有字符串长度相同
 * // s中的串联子串是指一个包含 words中所有字符串以任意顺序排列连接起来的子串
 * // 例如words = { "ab","cd","ef" }
 * // 那么"abcdef"、"abefcd"、"cdabef"、"cdefab"、"efabcd"、"efcdab"都是串联子串。
 * // "acdbef"不是串联子串，因为他不是任何words排列的连接
 * // 返回所有串联子串在s中的开始索引
 * // 你可以以任意顺序返回答案
 * // 测试链接 : https://leetcode.cn/problems/substring-with-concatenation-of-all-words/
 */
public class Code05_ConcatenationAllWords {

    public static int MAXN = 10001;

    public static int base = 499;

    public static long[] pow = new long[MAXN];

    public static long[] hash = new long[MAXN];

    //将s以%m 分组开头的数字开始
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();

        if (s == null || s.length() == 0 || words == null || words.length == 0)
            return ans;

        int sLen = s.length();
        int wordNum = words.length;
        int wordLen = words[0].length();
        int totalLen = wordLen * wordNum;
        if (s.length() < totalLen)
            return ans;

        HashMap<Long, Integer> debetMap = new HashMap<>();

        for (int i = 0; i < wordNum; i++) {
            long hashV = strhash(words[i]);
            debetMap.put(hashV, debetMap.getOrDefault(hashV, 0) + 1);
        }

        build(s);

        HashMap<Long, Integer> window = new HashMap<>();
        //外层循环从s%wordLen的不同起始位置开始
        for (int init = 0; init < wordLen && init + totalLen -1 < sLen; init++) {
            //从s的init开始,每wordLen个字符一组,进行窗口维护
            int debet = wordNum;
            //初步建立窗口,s长度>=wordLen*wordNum
            for (int l = init, r = init+wordLen, part = 0;
                 part < wordNum; l += wordLen, r += wordLen) {
                long currhashV = subhash(l, r);
                window.put(currhashV, window.getOrDefault(currhashV, 0) + 1);
                if (window.get(currhashV) <= debetMap.getOrDefault(currhashV, 0))
                    debet--;
            }

            if (debet == 0) {
                ans.add(init);
            }
            //s中以wordLen为单位的窗口移动
            for (int l1 = init, r1 = init + wordLen, l2 = init + totalLen, r2 = l2 + wordLen;
                    r2 <= sLen; l1+= wordLen, r1 +=wordLen, l2 += wordLen, r2+= wordLen) {
                long out = subhash(l1, r1);
                long in = subhash(l2, r2);
                window.put(out, window.get(out) - 1);
                //window 出一个substr块,如果window中out的count < debetMap中则表示有效串弹出一个
                if (window.get(out) < debetMap.getOrDefault(out,0))
                    debet++;
                window.put(in, window.getOrDefault(in, 0));
                if (window.get(in) <= debetMap.getOrDefault(in, 0 ))
                    debet--;
            }
            window.clear();
        }

        return ans;
    }

    //计算字符串的hash数组
    public static void build(String str) {
        pow[0] = 1;
        for (int j = 1; j < MAXN; j++) {
            pow[j] = pow[j - 1] * base;
        }
        hash[0] = str.charAt(0) - 'a' + 1;
        for (int j = 1; j < str.length(); j++) {
            hash[j] = hash[j - 1] * base + str.charAt(j) - 'a' + 1;
        }
    }

    // 范围是s[l,r)，左闭右开
    public static long subhash(int l, int r) {
        long ans = hash[r - 1];
        ans -= l == 0 ? 0 : (hash[l - 1] * pow[r - l]);
        return ans;
    }

    // 计算一个字符串的哈希值
    public static long strhash(String str) {
        if (str.equals("")) {
            return 0;
        }
        int n = str.length();
        long ans = str.charAt(0) - 'a' + 1;
        for (int j = 1; j < n; j++) {
            ans = ans * base + str.charAt(j) - 'a' + 1;
        }
        return ans;
    }

}
