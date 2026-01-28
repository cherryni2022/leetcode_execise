package leetcode.sort;

import java.util.Arrays;
import java.util.Comparator;


/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-13
 * https://leetcode.cn/problems/largest-number/
 * 179. 最大数
 * 给定一组非负整数 nums，重新排列每个数的顺序（每个数不可拆分）使之组成一个最大的整数。
 *
 * 注意：输出结果可能非常大，所以你需要返回一个字符串而不是整数。
 * 示例 1：
 *
 * 输入：nums = [10,2]
 * 输出："210"
 * 示例 2：
 *
 * 输入：nums = [3,30,34,5,9]
 * 输出："9534330"
 * 思路: 按高位排序, 高位相同的按次高位排序
 * 位数不同的如何比较: 3,30,34,32 -> 34,3, 32, 30
 */
public class largestNumber_179 {

    int first;
    int last;



    class myComparator implements Comparator<Integer> {

        @Override
        public int compare(Integer o1, Integer o2) {
            if (o1 == null) {
                return -1;
            } else if (o2 == null) {
                return 1;
            }
            int ret = compare1(o1, o2);
            return ret;
        }
    }

    public String largestNumber(int[] nums) {
        String ans = "";
        StringBuffer sb = new StringBuffer();
//        quicksort(nums, 0, nums.length - 1);
        Comparator cmp = new myComparator();
        Integer[] integers = Arrays.stream(nums).boxed().toArray(Integer[]::new);
        Arrays.sort(integers, cmp);
        if (integers[nums.length-1] == 0)
            return "0";
        for (int i = nums.length-1; i >= 0; i--) {
            //System.out.println("integers " + i + ":" + integers[i]);
            sb.append(String.valueOf(integers[i]));
        }

        return sb.toString();
    }

    //比较x,y 转换成long xy 与 yx 比较最简单, 担心出现溢出情况才写compare1版本
    public String largestNumber2(int[] nums) {
        int n = nums.length;
        // 转换成包装类型，以便传入 Comparator 对象（此处为 lambda 表达式）
        Integer[] numsArr = new Integer[n];
        for (int i = 0; i < n; i++) {
            numsArr[i] = nums[i];
        }

        Arrays.sort(numsArr, (x, y) -> {
            long sx = 10, sy = 10;
            while (sx <= x) {
                sx *= 10;
            }
            while (sy <= y) {
                sy *= 10;
            }
            return (int) (-sy * x - y + sx * y + x);
        });

        if (numsArr[0] == 0) {
            return "0";
        }
        StringBuilder ret = new StringBuilder();
        for (int num : numsArr) {
            ret.append(num);
        }
        return ret.toString();
    }

    public void quicksort(int[] nums, int l, int r) {
        if (l > r) return;
        int rand = (int)(Math.random()* (r-l+1));
        //随机划分数x
        int x = nums[l + rand];
        partition(nums, l, r, x);
        int left = first;
        int right = last;
        quicksort(nums, l, left - 1);
        quicksort(nums, right + 1, r);
    }

    //按x 划分 <x, =x, >x的区间
    public void partition(int[] nums, int l, int r, int x) {
        first = l;
        last = r;
        int i = l;
        while (i < last) {
            int ans = compare1(nums[i], x);
            if (ans == -1) {
                swap(nums,first, i);
                first++;
                i++;
            } else if (ans == 0) {
                i++;
            } else {
                swap(nums, last, i);
                last--;
            }
        }
    }

    public int compare(int x, int y) {
        if (x == y) return 0;
        int xb = 0;
        int yb = 0;
        int xo = x;
        int yo = y;
        while(xo > 0) {
            xb++;
            xo /=10;
        }

        while(yo > 0) {
            yb++;
            yo /= 10;
        }
        int a1 = x * (int)Math.pow(10, yb) + y;
        int b1 = y * (int)Math.pow(10, xb) + x;

        return a1 < b1 ?  -1 : 1;
    }

    //比较x,y 转换成long xy 与 yx 比较最简单, 担心出现溢出情况才写compare1版本
    //逐个数字比较
    public int compare1(int x, int y) {
        //按高位依次比较
        if (x == y) return 0;
        //x,y的位数
        int xb = 0;
        int yb = 0;
        int xo = x;
        int yo = y;
        if (xo == 0) {
            xb = 1;
        } else {
            while(xo > 0) {
                xb++;
                xo /=10;
            }
        }

        if (yo == 0) {
            yb = 1;
        } else {
            while (yo > 0) {
                yb++;
                yo /= 10;
            }
        }

        //1、在min(xb,yb) 位数内比较出大小, 比如 3235, 324, 第3位不一样 324 > 3235
        //2、在min(xb,yb) 位数内都相等,比如 x=34 与 y=34215, 34 > 34215,

        return compareRecur(x, y, xb, yb);

    }

    public int compareRecur(int x, int y, int xb, int yb) {
        System.out.println(
                "compareRecur:" + "x:" + x + ", y:" + y + ", xb:" + xb + ",yb:" +
                yb);
        int digitNum = Math.min(xb, yb);
        int diff = xb < yb ? yb - digitNum : xb - digitNum;
        int xo = x;
        int yo = y;
        int currXDigital = -1;
        int currYDigital = -1;
        while (digitNum > 0) {
            int xdivNum = 0;
            int ydivNum = 0;
            if (xb < yb) {
                xdivNum = (int)Math.pow(10, (digitNum - 1));
                ydivNum = (int)Math.pow(10, (digitNum + diff - 1));

            } else {
                xdivNum = (int)Math.pow(10, (digitNum + diff - 1));
                ydivNum = (int)Math.pow(10, (digitNum - 1));
            }

            currXDigital = xo/xdivNum;
            xo = xo % xdivNum;
            currYDigital = yo/ydivNum;
            yo = yo % ydivNum;

            if (currXDigital < currYDigital)
                return -1;
            else if (currXDigital > currYDigital) return 1;
            digitNum--;
        }
        if (xb == yb && currXDigital == currYDigital) return 0;
        else if (xb < yb) {
            System.out.println("xb < yb:" + "x:" + x + ", yo:" + yo + ", xb:" + xb + ",diff:" +
                    diff);
            return compareRecur(x, yo, xb, diff);
        } else {
            System.out.println("xb > yb:" + "xo:" + xo + ", y:" + y + ", diff:" + diff + ",yb:" +
                    yb);
            return compareRecur(xo, y, diff, yb);
        }
    }

    public int getDigitNum(int x) {
        int ans = 0;
        int xo = x;
        while(xo > 0) {
            ans++;
            xo /=10;
        }
        return ans;
    }

    public void swap(int[] nums, int i1, int i2) {
        int tmp = nums[i1];
        nums[i1] = nums[i2];
        nums[i2] = tmp;
    }

    public static void main(String[] args) {
        largestNumber_179 test = new largestNumber_179();
//        int x = 123;
//        int y = 45678;
        int x = 3;
        int y = 33;
        int ans = test.compare1(x, y);
        System.out.println("ans:" + ans);
//        int[] nums = {3,30,34,5,9};
        //int[] nums = {1,2,3,4,5,6,7,8,9,0};
        int[] nums = {3,43,48,94,85,33,64,32,63,66};

        String ret = test.largestNumber(nums);
        System.out.println("ret:" + ret);
    }
}
