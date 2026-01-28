package leetcode.array;

import java.util.Arrays;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-14
 *
 * 编程题：
 * 给定一个数 n，如 23121；给定一组数字 A 如 {2,4,9}，求由 A 中元素组成的、小于 n 的最大数，如小于 23121 的最大数为 22999。
 * 23121 {2,4,9} -> 22999
 * 100 {0,1,2} -> 22
 * 345 {0,6,7} -> 77
 * 110 {0,1,2} -> 102
 * 5432 {5,4,3} -> 5355
 *
 * 思路:从n的高位数字A 开始依次 在nums中找 <=A的最大数字
 * 1、找到一个"等于"当前位上数字A的数, 则继续看低一位
 * 2、找到一个"小于"当前位上数字A的数, 则后面的位数可以以nums中最大数字补
 * 3、如果找不到<=数字A的数, 则需要退回上一位, 找更小数, 就可以走2的逻辑
 * 4、如果到最高位没有满足<=A的数字,则生成的m 是 比n低一位的数由最大数字构成
 */
public class maxValueInArray {
    public void maxValue(int[] nums, int n) {
        //nums 中的数字按小到大排序
        Arrays.sort(nums);
        int digitals = digitalNum(n);
        //记录最终生成数字的每一位
        int[] path = new int[digitals];
        for (int i = 0; i < digitals; i++) {
            path[i] = -1;
        }
        int m = 0;
        int[] narr = new int[digitals];
        getNArray(n, digitals, narr);
        recur(nums, narr, 0, path, 0);

        System.out.println("result path:");
        for (int i = 0; i < digitals; i++) {
            System.out.print("," + path[i]);
        }
    }

    public boolean recur(int[] nums, int[] nArr, int nCurrIndex,
            int[] path, int pathIndex) {
        //n的位数已考察到最后一位满足条件
        if (nCurrIndex >= nArr.length) {
            return true;
        }
        int currDigital = nArr[nCurrIndex];
        //是否找到一个<=currDigital 的数字, 0位置(即最高位置)找到0不算
        int[] find = searchMax(nums,currDigital);
        //最高位 没找到<=currDigital的数字,简单降一位 用nums中最大数字补就可以
        if (nCurrIndex == 0 && (find[0] == 0 || find[0] == -1)) {
            padding(path, pathIndex, nums[nums.length-1], nArr.length - 1 - nCurrIndex);
            System.out.println("return=true-1 nCurrIndex==0 最高位没找到<=" + currDigital);
            return true;
        }
        if (find[0] == -1) {
            System.out.println("return=false-1 nCurrIndex=" + nCurrIndex + ", not find <=" +
                    currDigital + ",return last level");
            return false;
        } else if (find[0] == currDigital) {
            if (nCurrIndex == nArr.length - 1) {
                System.out.println("return=false-2 nCurrIndex==" + nCurrIndex + ", find = " +
                        "currDigital:" + currDigital + ", but lastIndex need return last level");
                path[pathIndex] = -1;
                return false;
            }
            //nums中<=currDigital的最大值 = currDigital的时候需要递归看下一位
            path[pathIndex] = find[0];
            int numIndex = find[1];
            boolean ret = recur(nums, nArr, nCurrIndex+1, path, pathIndex+1);
            if (ret) {
                //找到一个符合条件的最大值
                System.out.println("return=true-2 nCurrIndex==" + nCurrIndex + ", find = " +
                        "currDigital:" + currDigital + ", recur succ");
                return true;
            } else if (numIndex > 0) {
                //否则继续找当前位更小的数字,没有了就返回false, 回到上一层
                int next = nums[numIndex-1];
                path[pathIndex] = next;
                System.out.println("return=true-3 nCurrIndex==" + nCurrIndex + ", find = " +
                        "currDigital:" + currDigital + ", try less digital and padding:" + next);
                padding(path, pathIndex+1, nums[nums.length-1], nArr.length - 1 - nCurrIndex);
                return true;
            } else {
                //没有更小的数字了,只能回溯到上一层
                System.out.println("return=false-4 nCurrIndex==" + nCurrIndex + ", find = " +
                        "currDigital:" + currDigital + ", not succ return last level");
                path[pathIndex] = -1;
                return false;
            }
        } else if (find[0] < currDigital){
            //nums中<=currDigital的最大值 < currDigital
            path[pathIndex] = find[0];
            //后面位用nums中最大数字补就可以
            padding(path, pathIndex+1, nums[nums.length-1], nArr.length - 1 - nCurrIndex);
            System.out.println("return=true-3 nCurrIndex==" + nCurrIndex + ", find < currDigital:" +
                    find[0] +
                    "<" + currDigital);
            return true;
        }

        return false;
    }

    public void padding(int[] path, int pathIndex,
            int paddingDigital, int paddingLength) {
        for (int i = 0; i < paddingLength; i++) {
            path[pathIndex + i] = paddingDigital;
        }
    }
    //将n拆成每一位数字的数组
    public void getNArray(int n, int digitals, int[] arr) {
        int i = 0;
        int div = (int)Math.pow(10, digitals - 1);
        while (n > 0) {
            arr[i++] = n/div;
            n = n%div;
            div = div/10;
        }
        for (int j = 0; j < arr.length; j++) {
            System.out.print(", " + arr[j]);
        }
    }

    public int digitalNum(int n) {
        if (n == 0) return 1;
        int digital = 0;
        while (n > 0) {
            n = n/10;
            digital++;
        }
        return digital;
    }

    //查找<=findV的最大值 返回最大值及其nums中的index位置
    public int[] searchMax(int[] nums, int findV) {
        int ansV = -1;
        int ansIndex = -1;
        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            int mid = (l + r)/2;
            if (nums[mid] == findV) {
                ansV = findV;
                ansIndex = mid;
                break;
            } else if (nums[mid] < findV) {
                ansV = nums[mid];
                ansIndex = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        int[] ret = {ansV, ansIndex};
        return ret;
    }

    public static void main(String[] args) {
        maxValueInArray test = new maxValueInArray();
        //int[] nums = {2,3,3,5,7,8,9,11,15};
        //int[] ans = test.searchMax(nums, 2);
        //System.out.println("search ans:" + ans[0] + ", " + ans[1]);
//        int n = 230210;
//        int digitals = test.digitalNum(n);
//        System.out.println(n + " digitals:" + digitals);

//        int[] arr = new int[digitals];
//        test.getNArray(n, digitals, arr);
        /*
        *  23121 {2,4,9} -> 22999 -- done
         * 100 {0,1,2} -> 22   return 022有点问题
         * 345 {0,6,7} -> 77 -- done
         * 110 {0,1,2} -> 102 -- done
         * 5432 {5,4,3} -> 5355 -- done
        * */
        int[] nums = {0,1,2};
        int n = 100;
        test.maxValue(nums, n);

    }
}
