package leetcode.greedy;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-14
 * https://leetcode.cn/problems/jump-game/?envType=study-plan-v2&envId=top-100-liked
 * 55. 跳跃游戏
 *
 * https://leetcode.cn/problems/jump-game-ii/?envType=study-plan-v2&envId=top-100-liked
 * 45. 跳跃游戏 II
 */
public class canJump_55 {

    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            int reach = i + nums[i];
            if (maxReach < i) {
                return false;
            }
            if (reach > maxReach) {
                maxReach = reach;
            }
        }

        return maxReach >= nums.length - 1 ? true : false;
    }

    public boolean canJump1(int[] nums) {
        int curr = 0;
        int len = nums.length;

        while (curr < len) {
            int steps = nums[curr];
            int maxNext = 0;
            int nextIndex = curr;
            for (int i = 1; i <= steps; i++) {
                int index = curr + i;
                if (index < len && index + nums[index] > maxNext) {
                    maxNext = index + nums[index];
                    nextIndex = index;
                }
            }
            System.out.println("curr:" + curr + ",nextIndex:" + nextIndex + ", maxNext:" + maxNext);
            if (curr == len - 1) return true;
            if (nextIndex == curr) return false;
            curr = nextIndex;

        }
        return curr == len - 1 ? true : false;
    }

    //考虑每个位置index 的nums[index] 可到达的位置中
    // 选择下一步跳到"可以达到更远的位置"即index+nums[index]最大
    public int jump(int[] nums) {
        int ans = 0;
        int curr = 0;
        int len = nums.length;
        if (len <= 1) return 0;
        while (curr < len) {
            int steps = nums[curr];
            if (curr + steps >= len - 1) {
                System.out.println("curr:" + curr + ", step:" + steps + ", reach " + (len-1));
                ans++;
                break;
            }
            int maxNext = 0;
            int nextIndex = curr;
            for (int i = 1; i <= steps; i++) {
                int index = curr + i;
                if (index < len && index + nums[index] > maxNext) {
                    maxNext = index + nums[index];
                    nextIndex = index;
                }
            }
            //System.out.println("curr:" + curr + ",nextIndex:" + nextIndex + ", maxNext:" +maxNext);
            //if (curr == len - 1) return true;
            if (nextIndex == curr) break;
            curr = nextIndex;
            ans++;
        }
        return ans;
    }

    //官方更好的写法
    public int jump2(int[] nums) {
        int length = nums.length;
        int end = 0;
        int maxPosition = 0;
        int steps = 0;
        for (int i = 0; i < length - 1; i++) {
            maxPosition = Math.max(maxPosition, i + nums[i]);
            if (i == end) {
                end = maxPosition;
                steps++;
            }
        }
        return steps;
    }

    public static void main(String[] args) {
        canJump_55 test = new canJump_55();
        //int[] nums = {2,3,1,1,4};
        int[] nums = {2,3,0,1,4};
        //boolean ans = test.canJump(nums);
        int ans = test.jump(nums);
        System.out.println("ans:" + ans);
    }
}
