package leetcode.dp;

import java.util.Scanner;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-25
 * https://www.nowcoder.com/practice/736e12861f9746ab8ae064d4aae2d5a9
 *
 * 开始时你的能力是0，你的目标是从0号怪兽开始，通过所有的怪兽。
 * 如果你当前的能力，小于i号怪兽的能力，你必须付出money[i]的钱，贿赂这个怪兽，然后怪兽就会加入你，他的能力直接累加到你的能力上；如果你当前的能力，大于等于i号怪兽的能力，你可以选择直接通过，你的能力并不会下降，你也可以选择贿赂这个怪兽，然后怪兽就会加入你，他的能力直接累加到你的能力上。
 * 返回通过所有的怪兽，需要花的最小钱数。
 */
public class BuyMonster_nowcoder {

    //如果钱数值的范围小，能力数值的范围大
    // 则dp[i][j]的含义: 0~i的怪兽 用不超过j的钱数能获得的最大能力值
    public void compute1() {

    }

    //如果钱数值的范围大，能力数值的范围小
    // 则dp[i][j]的含义: 0~i的怪兽 用j的能力花费的最少money
    public void compute2() {

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // 注意 hasNext 和 hasNextLine 的区别
        while (in.hasNextInt()) { // 注意 while 处理多个 case
            int a = in.nextInt();
            int b = in.nextInt();
            System.out.println(a + b);
        }
    }
}
