package leetcode.company;

import java.util.PriorityQueue;
import java.util.Random;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-28
 * 来自google面试题
 * 数组arr 长度n, 表示n个服务员 每个人服务一个人的时间
 * 给定一个正数m, 表示m个人在等位
 * 如果你是刚来的人, 需要等多久时间
 * 假设：m>>n, n<=1000, m<=10的9次方
 */
public class googleMinWaitTime {

    //思路1: 堆模拟
    // 利用小跟堆, 将服务时间(startTime, serverTime)放入minHeap,
    // 以startTime为排序键
    // 时间复杂度 m * log(n), (由于m很大 时间复杂度超过限制)
    public static int minWaitingTime1(int[] arr, int m) {
        int ans = 0;
        if (arr == null || arr.length == 0) return -1;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)-> (a[0] - b[0]));
        for (int i = 0; i < arr.length; i++)
            minHeap.add(new int[] {0, arr[i]});

        for (int i = 0; i < m; i++) {
            int[] curr = minHeap.poll();
            curr[0] += curr[1];
            minHeap.add(curr);
        }
        return minHeap.peek()[0];
    }

    //思路2: 二分答案法
    // 由于需要的最大时间即最坏情况需要的时间是arr中minV * m, 即都由minV的服务员服务需要的时间
    // 那么二分答案: 计算 x分钟时间 可以服务多少人(y), 如果 y<m 则继续二分计算后半段答案
    // 否则继续二分前半段答案
    public static int minWaitingTime2(int[] arr, int m) {
        if (arr == null || arr.length == 0) return -1;
        int minV = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            minV =  Math.min(minV, arr[i]);
        }

        //则需要等待的最大可能时间是 time = minV * m
        // 在time空间上二分搜索 计算在要求的时间上能服务多少人
        // 二分答案法的前提:当然是time 和服务的人数 是具有相同的单调性的
        int ans = 0;
        int left = 0;
        int right = minV * m;
        int mid = 0;
        //二分搜索 找m
        while (left <= right) {
            mid = left + (right - left)/2;
            //计算在要求的时间上能服务多少人,已经开始的也算,而不是仅仅服务完的
            int coverPerson = 0;
            for (int num : arr) {
                coverPerson += (mid/num) + 1;
            }
            if (m + 1 <= coverPerson) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public static int[] randomGenerateArr(int len, int value) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = (int) (Math.random() * value) + 1;
        }
        return arr;
    }

    public static void main(String[] args) {
        int testLoop = 20000;
        //随机生成arr 和 服务的人m
        int maxArrLen = 50; //长为50的数组
        int ranValue = 30; //服务时间在1~30之间
        int mMax = 3000;
        for (int i = 0; i < testLoop; i++) {
            System.out.println("test loop:" + i);
            int len = (int) (Math.random() * maxArrLen) + 1;
            int[] arr = randomGenerateArr(len, ranValue);
            int m = (int)(Math.random() * mMax);
            //System.out.println("arr len:" + arr.length + ", m:" + m);
            int ans1 = minWaitingTime1(arr, m);
            //System.out.println("ans1:" + ans1);
            int ans2 = minWaitingTime2(arr, m);
            //System.out.println("ans2:" + ans2);
            if (ans1 != ans2) {
                System.out.println("wrong case!!!");
                for (int num : arr) {
                    System.out.print(num + ",");
                }
                System.out.println();
                System.out.println("m:" + m);
                System.out.println("ans1:" + ans1);
                System.out.println("ans2:" + ans2);
            }
        }
    }
}
