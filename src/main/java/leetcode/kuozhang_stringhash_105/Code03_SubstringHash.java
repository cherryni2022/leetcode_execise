package leetcode.kuozhang_stringhash_105;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-04
 * // 字符串哈希得到子串哈希
 * // 利用字符串哈希的便利性替代KMP算法
 * // 测试链接 : https://leetcode.cn/problems/find-the-index-of-the-first-occurrence-in-a-string/
 * 思路一：kmp算法可解
 * 思路二:string 转化成long hash 值比较
 */
public class Code03_SubstringHash {

    public static int MAXN = 100005;

    public static int base = 499;

    public static long[] pow = new long[MAXN];

    public static long[] hash = new long[MAXN];

    //将一个字符串str 生成数组hash[]
    //整个字符串"bacddae"的hash[0] =  'b' - 'a' + 1;
    // hash[i] = hash[i-1] * base + s[i]-'a' + 1;
    public static void build(char[] s, int n) {
        pow[0] = 1;
        for (int i = 1; i < n; i++) {
            pow[i] = pow[i - 1] * base;
        }
        hash[0] = s[0] - 'a' + 1;
        for (int i = 1; i < n; i++) {
            hash[i] = hash[i - 1] * base + s[i] - 'a' + 1;
        }
    }

    // 返回s[l...r]的哈希值
    // 整个字符串"bacddae", 根据生成的hash[],那么中间任意子串 "cd"的计算可以直接得到
    // hash[r] - hash[l-1] * base^(r-l+1)
    public static long hash(int l, int r) {
        long ans = hash[r];
        if (l > 0) {
            ans -= hash[l - 1] * pow[r - l + 1];
        }
        return ans;
    }

    public static int strStr(String str1, String str2) {
        char[] s1 = str1.toCharArray();
        char[] s2 = str2.toCharArray();
        int n = s1.length;
        int m = s2.length;
        build(s1, n);
        long h2 = s2[0] - 'a' + 1;
        for (int i = 1; i < m; i++) {
            h2 = h2 * base + s2[i] - 'a' + 1;
        }
        for (int l = 0, r = m - 1; r < n; l++, r++) {
            if (hash(l, r) == h2) {
                return l;
            }
        }
        return -1;
    }

}
