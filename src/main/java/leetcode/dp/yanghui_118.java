package leetcode.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-10
 * https://leetcode.cn/problems/pascals-triangle/?envType=study-plan-v2&envId=top-100-liked
 */
public class yanghui_118 {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        if (numRows == 1) {
            List<Integer> currLevel = new ArrayList<>();
            currLevel.add(1);
            ans.add(currLevel);
        } else {
            List<Integer> Level1 = new ArrayList<>();
            Level1.add(1);
            ans.add(Level1);
            List<Integer> Level2 = new ArrayList<>();
            Level2.add(1);
            Level2.add(1);
            ans.add(Level2);
            for (int row = 2; row < numRows; row++) {
                List<Integer> lastLevel = ans.get(row - 1);
                List<Integer> currLevel = new ArrayList<>();
                currLevel.add(1);
                for (int i = 0; i < lastLevel.size() - 1; i++) {
                    currLevel.add(lastLevel.get(i) + lastLevel.get(i+1));
                }
                currLevel.add(1);
                ans.add(currLevel);
            }
        }
        return ans;
    }

    public void recur_process(int numRows, List<List<Integer>> ans) {
        List<Integer> curr = new ArrayList<>();
        if (numRows == 1) {
            curr.add(1);
            ans.add(curr);
            return;
        }
        if (numRows == 2) {
            curr.add(1);
            curr.add(1);
            ans.add(curr);
            return;
        }
        recur_process(numRows - 1, ans);
        List<Integer> lastLevel = ans.get(numRows - 1);
        curr.add(1);
        for (int i = 0; i < lastLevel.size() - 1; i++) {
            curr.add(lastLevel.get(i) + lastLevel.get(i+1));
        }
        curr.add(1);
        ans.add(curr);
        return;
    }

}
