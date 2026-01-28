package leetcode.kuozhang_107;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-03
 * 有一个10G的文件 每行是一个整数
 * 5G的内存, 需要输出一个排序后的文件
 *
 * 思路:
 * 1、5G的内存用来 维护一个大根堆heap维护k个整数(k = 5*2^30/(4+4+4) 个整数),
 *   另外用treeMap维护这些数的频率统计
 * 2、过一遍文件生成heap, 此时heap中是文件的最小k个数以及其频率
 * 3、基于上述的信息将最小的k个数(按其次数)输出到文件
 * 4、同时记录此时heap的最大值m
 * 5、再次过一遍文件只考虑 >m的数, 仍然构建heap和treemap
 */
public class fileSort_zuo107 {

    public void func() {

    }

    public static void main(String[] args) {

    }
}
