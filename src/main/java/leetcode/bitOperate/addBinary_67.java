package leetcode.bitOperate;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-06-18
 * https://leetcode.cn/problems/add-binary/?envType=study-plan-v2&envId=top-interview-150
 * 给你两个二进制字符串 a 和 b ，以二进制字符串的形式返回它们的和。
 * 示例 1：
 *
 * 输入:a = "11", b = "1"
 * 输出："100"
 * 示例 2：
 *
 * 输入：a = "1010", b = "1011"
 * 输出："10101"
 *
 * 思路一:
 * 1、直接遍历字符串
 *
 * 思路二:
 * 1、将string转化成 对应的int
 * 2、int相加
 * 3、int 转化成bit字符串
 *
 * 1 0 1 -> 0  进一位
 */
public class addBinary_67 {


    public String addBinary(String a, String b) {
        int lastAdd = 0;
        int i = a.length() - 1;
        int j = b.length() - 1;
        StringBuffer ans = new StringBuffer();
        while (i >= 0 || j >= 0) {
            int aint = i >= 0 ? a.charAt(i) - '0' : 0;
            int bint = j >= 0 ? b.charAt(j) - '0' : 0;
            int curr = aint ^ bint ^ lastAdd;
            int sum = aint + bint + lastAdd;
            lastAdd = sum/2;
            ans.append(curr);
            i--;
            j--;
        }
        ans.append(lastAdd == 1 ? 1 : "");
        return ans.reverse().toString();
    }
}
