package leetcode.sort.search;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-01
 * https://leetcode.cn/problems/super-palindromes/
 * 906. 超级回文数
 * 根据数据量分析算法
 * 如果一个正整数自身是回文数，而且它也是一个回文数的平方，那么我们称这个数为超级回文数。
 *
 * 现在，给定两个正整数 L 和 R （以字符串形式表示），返回包含在范围 [L, R] 中的超级回文数的数目
 *
 *
 */
public class superpalindromesInRange_906 {

    /*
    * 由于L和R 都是10^18 级别的数据
    * 思路：1、1~10^9 范围的回文数x, 再判断 x^2 是否在10^18 内
    * 2、回文数x 怎么找(找x的前半段), 通过种子a(枚举 1~10^5) 列出其奇数和偶数的回文
    * 3、比如 12 -> 生成回文 1221, 121 -> 121^2 和 1221^2
    * */
    public int superpalindromesInRange(String left, String right) {

        return 0;
    }

}
