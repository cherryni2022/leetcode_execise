package leetcode.dp;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-29
 * 354. 俄罗斯套娃信封问题
 * https://leetcode.cn/problems/russian-doll-envelopes/description/
 * 最长递增子序列的变种
 */
public class maxEnvelopes_354 {
    /*
     * 给一堆信封每个信封长宽构成 [5,3],[2,1],[1,3],[2,2],[5,7],[1,1]
     * 354. 俄罗斯套娃信封问题
     * https://leetcode.cn/problems/russian-doll-envelopes/description/
     * */
    class Envelope {
        int height = 0;
        int width = 0;
        public Envelope(int width, int height) {
            this.height = height;
            this.width = width;
        }
    }

    class myComparator implements Comparator<Envelope> {

        @Override
        public int compare(Envelope o1, Envelope o2) {
            if (o1 == null) {
                return -1;
            } else if (o2 == null) {
                return 1;
            }
            int ret = o1.width == o2.width ? (o2.height - o1.height) : o1.width - o2.width;
            return ret;
        }
    }

    public int maxEnvelopes(int[][] envelopes) {
        int max = 1;
        //排序:1、按信封宽 小->大排序 2、相同宽 则按 高 大->小
        //后面 将 高的数抽成一个 数组A
        //在数组A 找最长递增子序列
        Envelope[] envs = new Envelope[envelopes.length];
        for (int i = 0; i < envelopes.length; i++) {
            Envelope env = new Envelope(envelopes[i][0],envelopes[i][1]);
            envs[i] = env;
        }
        Arrays.sort(envs, new myComparator());

        /*for (int i = 0; i < envs.length; i++) {
            System.out.println("[" + envs[i].width + "," + envs[i].height + "]");
        }*/
        //以Envelope的 height 选最长递增子序列
        // 长度为k的递增子序列 end的最小值
        int[] ends = new int[envs.length+1];
        ends[1] = envs[0].height;
        int maxEndIdx = 1;

        for (int i = 1; i < envs.length; i++) {
            int left = 0;
            int right = maxEndIdx;
            int x = envs[i].height;
            //在ends中find <=x 的最大值
            int find = 0;
            while (left <= right) {
                int mid = left + (right - left)/2;
                if (ends[mid] < x) {
                    find = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            if (find == maxEndIdx) {
                //最长子序列长度可以 加大
                maxEndIdx++;
                ends[maxEndIdx] = x;
            } else {
                if (x < ends[find + 1])
                    ends[find + 1] = x;
            }
        }

        return maxEndIdx;
    }

    public static void main(String[] args) {
        maxEnvelopes_354 test = new maxEnvelopes_354();
        //int[][] envelopes = {{5,4},{5,3},{5,7},{6,1},{6,4},{6,18},{2,3},{2,1}};
        int[][] envelopes = {{1,1},{1,1},{1,1}};
        int ans = test.maxEnvelopes(envelopes);
        System.out.println("ans:" + ans);
    }
}
