package leetcode.sort.Heap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-25
 * https://leetcode.cn/problems/kth-largest-element-in-an-array/?envType=study-plan-v2&envId=top-100-liked
 * 215. 数组中的第K个最大元素
 */
public class findKthLargest_215 {


    //基于堆的方法 时间复杂度：O(nlog⁡n)
    public int findKthLargest(int[] nums, int k) {
        int size = nums.length;

        buildHeap(nums, size);
        int heapSize = size;
        for (int i = 0; i < k; i++) {
            swap(nums, 0, --heapSize);
            heapify(nums, 0, heapSize);
        }
        return nums[size - k];
    }

    public void buildHeap(int[] heap, int size) {
        for (int i = size - 1; i >=0; i--) {
            heapify(heap, i, size);
        }
    }

    public void heapInsert(int[] heap, int index, int size) {
        //任意结点的parent
        int parent = (index - 1)/2;
        while (heap[index] > heap[parent]) {
            swap(heap, index, parent);
            index = parent;
        }
    }

    //向下调整, index 位置的数变小了
    public void heapify(int[] heap, int index, int size) {
        int left = index * 2 + 1;
        while (left < size) {
            //left 和right 找最大的孩子
            int best = (left + 1 < size && heap[left] < heap[left+1]) ? left + 1 : left;
            if (heap[index] >= heap[best]) {
                break;
            }
            //heap[index] < heap[best], 需要调整
            swap(heap, best, index);
            index = best;
            left = index * 2 + 1;
        }
    }

    public void swap(int[] heap,int x, int y) {
        int tmp = heap[x];
        heap[x] = heap[y];
        heap[y] = tmp;
    }

    public static void main(String[] args) {
        findKthLargest_215 test = new findKthLargest_215();

    }

}
