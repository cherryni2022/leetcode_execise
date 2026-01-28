package leetcode.kuozhang_107;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-03-03
 *
 * 热词问题
 * 某搜索公司一天的用户搜索词汇是100亿规模的数据量
 * 每个搜索词汇不超过64字节
 * 请设计一种每天从凌晨0点开始重新统计
 *
 * 当天的任何时刻都能快速显示Top100高频词的可行办法
 *
 * 思路:
 * 1、假设搜索规模的服务分布在n台机器上(100台)
 * 2、每台或每个hash桶的所有搜索数据 基于词频构造的小跟堆heap, 搜集top100高词频
 * 3、再将这n个分片的heap 构造成 一个更上一层heap --- 就像hbase查询的嵌套heap结构
 */
public class hotterm_zuo107 {

    public static void main(String[] args) {

    }
}
