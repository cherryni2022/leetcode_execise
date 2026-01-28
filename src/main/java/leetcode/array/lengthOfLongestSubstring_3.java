package leetcode.array;

import java.util.HashMap;
import java.util.Map;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-21
 */
public class lengthOfLongestSubstring_3 {

    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        if (len <= 1) return len;
        Map<Character, Integer> map = new HashMap<>();
        int l = 0;
        int r = 1;
        int maxSub = 1;

        map.put(s.charAt(0), 0);
        while (r < len) {
            //判断[l,r]是否有重复字符
            char curr = s.charAt(r);
            if (map.getOrDefault(curr, -1) >= l) {
                l = map.get(curr) + 1;
            }
            maxSub = Math.max(maxSub, r - l + 1);
            //更新char 的lastIdx
           map.put(curr, r);
           r++;
        }
        return maxSub;
    }

    public static void main(String[] args) {

    }
}
