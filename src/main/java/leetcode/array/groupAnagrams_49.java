package leetcode.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-22
 * https://leetcode.cn/problems/group-anagrams/?envType=study-plan-v2&envId=top-100-liked
 */
public class groupAnagrams_49 {

    /*
    * 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
    * 输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
    *
    * 思路：
    * 1、每个str 转换成char[] 记录每个char的cnt(如果能用bitmap 就好了),
    *   再想如何能转换成一个特征值作为key
    * 2、异位词的key都相同,放到map中
    *
    * */
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<String, List<String>>();
        //Map<Integer, List<String>> map = new HashMap<Integer, List<String>>();
        for (String str : strs) {
            int[] chCnt = new int[26];

            int length = str.length();
            for (int i = 0; i < length; i++) {
                chCnt[str.charAt(i) - 'a']++;
            }

            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < 26; i++) {
                if (chCnt[i] != 0) {
                    sb.append((char) ('a' + i));
                    sb.append(chCnt[i]);
                }
            }
            String key = sb.toString();

            List<String> list = map.getOrDefault(key, new ArrayList<String>());
            list.add(str);
            map.put(key, list);

        }
        return new ArrayList<List<String>>(map.values());
    }

    /*
    * https://leetcode.cn/problems/longest-consecutive-sequence/submissions/?envType=study-plan-v2&envId=top-100-liked
    * */
    public int longestConsecutive(int[] nums) {
        Set<Integer> num_set = new HashSet<Integer>();
        for (int num : nums) {
            num_set.add(num);
        }

        int longestStreak = 0;

        for (int num : num_set) {
            if (!num_set.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (num_set.contains(currentNum + 1)) {
                    currentNum += 1;
                    currentStreak += 1;
                }

                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        String[] strs = {"ac","d"};

    }

}
