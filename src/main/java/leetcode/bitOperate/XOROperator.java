package leetcode.bitOperate;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-11
 */
public class XOROperator {

    //1、异或运算 即无进位想加
    //2、满足交换律，结合律，即同一批数据异或 与运算顺序无关，最后结果都一样
    //3、n^0=n  n^n=0

    //x,y 必须分别是不同的内存空间, 如果是数组下标访问要注意！！！
    public void swap(int x, int y) {
        System.out.println("x:" + x + ", y:" + y);
        x = x ^ y;
        y = x ^ y;
        x = x ^ y;
        System.out.println("x:" + x + ", y:" + y);
    }

    public int missNumber(int[] nums) {
        int eorAll = 0;
        int eorArr = 0;
        for (int i = 0; i < nums.length; i++) {
            eorAll ^= i;
            eorArr ^= nums[i];
        }
        eorAll ^= nums.length;
        return eorAll ^ eorArr;
    }

    public void xor(int a) {
        if ((a ^ 10) == 0 || (a ^ 200) == 0 || (a ^ 3000) == 0) {
            System.out.println("true (a == 10 || a == 200 || a == 3000)");
        } else {
            System.out.println("false");
        }
    }

    //提取二进制数 最右侧的1
    //0b0010001010 => 0b0000000010
    //  n & (~n + 1)
    public void extractRightOne() {
        //如果不是负数最小值, 任意整数a, -a = ~a + 1
        int a = 0b0101000110;
        int b = (~a) + 1;
        System.out.println("a:" + a);
        printBinary(a);
        System.out.println("b:" + b);
        printBinary(b);
        int c = a & b;
        printBinary(c);
    }

    public void printBinary(int num) {
        for (int i = 31; i>=0; i--) {
            System.out.print((num & (1<<i)) == 0 ? "0" : "1");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        XOROperator test = new XOROperator();
        test.xor(3001);
        //test.swap(10, 20);
        //test.extractRightOne();
    }
}
