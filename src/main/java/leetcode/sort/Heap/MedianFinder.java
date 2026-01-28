package leetcode.sort.Heap;

import java.util.HashMap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-20
 */
public class MedianFinder {

    class MinHeap {
        int[] heap;
        int capacity;
        int size;

        public MinHeap(int capacity) {
            this.capacity = capacity;
            size = 0;
            heap = new int[capacity];
        }

        public MinHeap(int[] arr) {
            capacity = arr.length;
            size = capacity;
            heap = arr;
        }

        public MinHeap(int[] arr, int capacity, int size) {
            this.heap = arr;
            this.capacity = capacity;
            this.size = size;
        }
        public void heapAdd(int value) {
            if (size >= capacity) return;
            heap[size++] = value;
            heapInsert(heap, size-1);
        }

        public int heapPop() {
            if (size > 0) {
                //弹出heap[0], heap[0] = heap[size]
                int ret = heap[0];
                heap[0] = heap[--size];
                heapify(heap, 0, size);
                return ret;
            } else {
                return Integer.MAX_VALUE;
            }
        }

        public int peek() {
            if (size > 0) {
                return heap[0];
            }
            return Integer.MAX_VALUE;
        }

        public void buildHeap() {

        }

        //从底向上 判断是否满足最小堆结构
        public void heapInsert(int[] heap, int index) {
            int parent = (index - 1)/2;
            //最后index = 0; parent = (index-1)/2 也为0 跳出while
            while (heap[index] < heap[parent]) {
                swap(heap, index, parent);
                index = parent;
                parent = (index - 1)/2;
            }
        }

        //向下调整, index 位置的数变大了
        public void heapify(int[] heap, int index, int size) {
            //left = index * 2 + 1, right = index * 2 + 2
            //取 left和right 中小的数
            int left = index * 2 + 1;
            while (left < size) {
                int best = left + 1 < size && heap[left+1] < heap[left] ?
                        left+1 : left;
                if (heap[index] <= heap[best]) break;
                swap(heap, index, best);
                index = best;
                left = index * 2 + 1;
            }
        }

        public void swap(int[] heap, int x, int y) {
            int tmp = heap[x];
            heap[x] = heap[y];
            heap[y] = tmp;
            //位运算交换 但x不能等于y
        /*heap[x] = heap[x] ^ heap[y];
        heap[y] = heap[x] ^ heap[y];
        heap[x] = heap[x] ^ heap[y];
        */
        }
    }
    public MedianFinder() {

    }

    public void addNum(int num) {

    }

    public double findMedian() {

        return 0;
    }

    public static void main(String[] args) {
        MedianFinder obj = new MedianFinder();
        int[] nums = {1,2,3};
        for (int num : nums)
            obj.addNum(num);
        double param_2 = obj.findMedian();
    }
}
