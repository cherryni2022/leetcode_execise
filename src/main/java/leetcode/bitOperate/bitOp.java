package leetcode.bitOperate;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-11
 */
public class bitOp {

    public void opTest1() {
        int x = 78;
        System.out.println("x:" + x);
        System.out.println("=======x==========");
        int y = 0b001010100;
        System.out.println("y:" + y);
        System.out.println("=======y==========");
        int z = 0x4e;
        System.out.println("z:" + z);
        System.out.println("=======z==========");
    }

    public void opTest2() {
        //如果不是负数最小值, 任意整数a, -a = ~a + 1
        int a = 0b0101000110;
        int b = (~a) + 1;
        System.out.println("a:" + a);
        System.out.println("b:" + b);
    }

    public void printBinary(int num) {
        for (int i = 31; i>=0; i--) {
            System.out.print((num & (1<<i)) == 0 ? "0" : "1");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        bitOp test = new bitOp();
        test.opTest2();
        test.printBinary(78);
        test.printBinary(1356);
    }
}
