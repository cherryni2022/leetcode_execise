package leetcode.kuozhang_107;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-03
 * 2^32 范围内的数(43亿+), 一个文件中有40亿数
 * 1、1GB的内存空间,找到文件中所有没出现的数
 * 2、1GB的内存空间,找文件中出现次数大于2的数
 * 3、3KB的内存空间,只用找出一个文件中没出现过的数
 * 4、内存只有几个变量,只用找出一个文件中没出现过的数
 * 5、内存3KB,找出40亿个整数的中位数
 */
public class bitAlgorithm_zuo107 {

    public void func1() {

    }

    public void func2() {

    }

    /*
    * 思路:
    * 1、3000bytes/4 = 750个整数 不超过750的2的幂是512
    * 2、将整个数据空间分为512个均匀的段(2^32 / 2^9 = 2^22 = 8388608),
    *   用512个int分别统计这些段中有哪些数出现过的cnt
    * 3、找出一个段的count < 2^32-1/512 的, 说明这个段中 有没出现过的数
    * 4、再对这个段的数进一步分成512个段
    * */
    public void func3() {

    }

    /*
    * 思路:类似问题3, 只是每次只能用二分
    * */
    public void func4() {

    }

    /*
    * 3KB内存无法全排序
    * 思路:还是问题3分段考虑的思想
    * 分别统计每个段区间的数的cnt, 累加一直到 +cnt_m的时候超过20亿
    * */
    public void func5() {

    }

    public static void main(String[] args) {
        long x = 1 << 23;
        System.out.println(x);
    }
}
