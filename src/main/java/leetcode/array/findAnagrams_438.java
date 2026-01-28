package leetcode.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-21
 */
public class findAnagrams_438 {

    /*
    * 1、p 生成一个phashset
    * 2、s 中[l,r] r-l+1=plen && 每个char 在phashset中存在且个数一致
    * 比如 p:a,b,c 那么r-l+1 窗口内必须
    * -- 成功找到
    * 3、currChar 不存在 滑动窗口变化l,r
    * */
    public List<Integer> findAnagrams2(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int plen = p.length();
        int slen = s.length();
        if (slen < plen) {
            return result;
        }

        int[] sCount = new int[26];
        int[] pCount = new int[26];
        for (int i = 0; i < plen; ++i) {
            ++sCount[s.charAt(i) - 'a'];
            ++pCount[p.charAt(i) - 'a'];
        }

        if (Arrays.equals(sCount, pCount)) {
            result.add(0);
        }
        //窗口大小总是plen, 第一个窗口已经判断, 每次将窗口往后挪动一步,判断是否符合
        for (int i = 0; i < slen - plen; i++) {
            --sCount[s.charAt(i) - 'a'];
            ++sCount[s.charAt(i + plen) - 'a'];

            if (Arrays.equals(sCount, pCount)) {
                result.add(i + 1);
            }
        }

        return result;
    }

    //优化过, 不用每次判断 连个scount和pcount是否相等
    public List<Integer> findAnagrams(String s, String p) {
        int sLen = s.length(), pLen = p.length();

        if (sLen < pLen) {
            return new ArrayList<Integer>();
        }

        List<Integer> ans = new ArrayList<Integer>();
        int[] count = new int[26];
        for (int i = 0; i < pLen; ++i) {
            ++count[s.charAt(i) - 'a'];
            --count[p.charAt(i) - 'a'];
        }

        int differ = 0;
        for (int j = 0; j < 26; ++j) {
            if (count[j] != 0) {
                ++differ;
            }
        }

        if (differ == 0) {
            ans.add(0);
        }

        for (int i = 0; i < sLen - pLen; ++i) {
            if (count[s.charAt(i) - 'a'] == 1) {  // 窗口中字母 s[i] 的数量与字符串 p 中的数量从不同变得相同
                --differ;
            } else if (count[s.charAt(i) - 'a'] == 0) {  // 窗口中字母 s[i] 的数量与字符串 p 中的数量从相同变得不同
                ++differ;
            }
            --count[s.charAt(i) - 'a'];

            if (count[s.charAt(i + pLen) - 'a'] == -1) {  // 窗口中字母 s[i+pLen] 的数量与字符串 p 中的数量从不同变得相同
                --differ;
            } else if (count[s.charAt(i + pLen) - 'a'] == 0) {  // 窗口中字母 s[i+pLen] 的数量与字符串 p 中的数量从相同变得不同
                ++differ;
            }
            ++count[s.charAt(i + pLen) - 'a'];

            if (differ == 0) {
                ans.add(i + 1);
            }
        }

        return ans;
    }


    public List<Integer> findAnagrams3(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int plen = p.length();
        int slen = s.length();
        if (slen < plen) {
            return result;
        }
        HashSet<Character> pset = new HashSet<>();
        for (int i = 0; i < plen; i++) {
            pset.add(p.charAt(i));
        }

        int l = 0, r = 0;
        while (r < slen) {
            char curr = s.charAt(r);
            //只判断存在有问题,字符可能重复,所以s窗口内各字符个数必须与p的字符个数一致
            if (pset.contains(curr)) {
                if (r - l + 1 == plen) {
                    result.add(l);
                    l++;
                    r++;
                } else {
                    r++;
                }
            } else {
                r++;
                l = r;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        findAnagrams_438 test = new findAnagrams_438();
        List result = test.findAnagrams(s,p);
        System.out.println("result:" + result);
    }
}
