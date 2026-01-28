package leetcode.sort.backtracing;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-19
 * https://leetcode.cn/problems/palindrome-partitioning/?envType=study-plan-v2&envId=top-100-liked
 * 131. 分割回文串
 */
public class partition_131 {

    /*
    * 最多分 s.len 段, 最少分 1段
    * */
    public List<List<String>> partition(String s) {

        List<List<String>> ans = new ArrayList<>();
        if (s == null || s.length() == 0) return ans;

        //最多分 n 段, 最少分 1段
        //分n段 每个字符 一段, 是合法的回文
        // 1段 需要判断整个s是否合法
        List<String> path = new ArrayList<>();
        backTrace(s, 1, 0, path, ans);
        return ans;
    }

    //回溯在每个位置选择分割或不分割
    //str "abc" 需要选择分割的位置1~n-1
    public void backTrace(String s, int pos, int strStartIdx,
            List<String> path,
            List<List<String>> ans) {
        if (pos == s.length()) {
            String str = s.substring(strStartIdx, pos);
            System.out.println("finish try str:" + str);
            if (valid(str)) {
                System.out.println("finish valid str:" + str);
                path.add(str);
                System.out.println("finish a valid split path:" + path);
                if (path.size() > 0) {
                    ans.add(new ArrayList<>(path));
                    path.remove(path.size()-1);
                }
            } else {
                System.out.println("finish inValid str:" + str);
            }
            return;
        }

        //当前位置不分割
        backTrace(s, pos + 1, strStartIdx, path, ans);

        //当前位置选择分割
        String str = s.substring(strStartIdx, pos);
        System.out.println("try split at pos:" + pos + ", strStartIdx:" + strStartIdx + ",str:" +
                str);
        if (valid(str)) {
            System.out.println("try split at pos:" + pos + ", strStartIdx:" + strStartIdx
                            + ",str valid:" + str);
            path.add(str);
            backTrace(s, pos + 1, pos, path, ans);
            path.remove(path.size()-1);
            //if (path.size() > 0) path.remove(path.size()-1);
        }
    }

    public boolean valid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            stack.add(s.charAt(i));
        }
        boolean isValid = true;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != stack.pop())
                isValid = false;
        }
        return isValid;
    }

    public static void main(String[] args) {
        partition_131 test = new partition_131();
//        String str = "aab";
        String str = "bb";
        List<List<String>> ans = test.partition(str);
        System.out.println("ans:" + ans);
        System.out.println("ans size:" + ans.size());
    }


}
