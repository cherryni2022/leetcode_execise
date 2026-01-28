package leetcode.array;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-25
 */
public class longestCommonPrefix_14 {
    public String longestCommonPrefix(String[] strs) {
        StringBuffer sb = new StringBuffer();
        if (strs == null || strs.length == 0)
            return "";
        String nowLCP = strs[0];

        for (int i = 1; i < strs.length; i++) {
            nowLCP = lCommonPrefix(nowLCP, strs[i]);
            if (nowLCP.length() == 0)
                break;
        }
        return nowLCP;
    }

    public String lCommonPrefix(String str1, String str2) {
        int len = Math.min(str1.length(), str2.length());
        int index = 0;
        while (index < len && str1.charAt(index) == str2.charAt(index)) {
            index++;
        }
        return str1.substring(0, index);


    }

}
