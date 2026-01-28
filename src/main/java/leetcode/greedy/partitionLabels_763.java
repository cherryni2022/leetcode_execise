package leetcode.greedy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-21
 */
public class partitionLabels_763 {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();
        //1、遍历一遍统计所有字符出现的次数
        int[] chCnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            chCnt[s.charAt(i) - 'a']++;
        }
        int i = 0;
        int diffCharCnt = 0;
        int zeroCharCnt = 0;
        int partitionSize = 0;
        HashSet<Character> diffChar = new HashSet<>();
        while (i < s.length()) {
            char ch = s.charAt(i);
            if (!diffChar.contains(ch)) {
                diffCharCnt++;
                diffChar.add(ch);
            }
            chCnt[ch-'a']--;
            if (chCnt[ch-'a'] == 0) {
                zeroCharCnt++;
            }
            i++;
            partitionSize++;
            //结算一段
            if (diffCharCnt == zeroCharCnt) {
                ans.add(partitionSize);
                diffCharCnt = 0;
                zeroCharCnt = 0;
                partitionSize = 0;
                diffChar.clear();
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        partitionLabels_763 test = new partitionLabels_763();
        String str = "ababcbacadefegdehijhklij";
        List ans = test.partitionLabels(str);
        System.out.println("ans:" + ans);
    }

}
