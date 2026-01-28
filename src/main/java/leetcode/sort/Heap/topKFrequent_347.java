package leetcode.sort.Heap;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-20
 * https://leetcode.cn/problems/top-k-frequent-elements/?envType=study-plan-v2&envId=top-100-liked
 * 347. 前 K 个高频元素
 */
public class topKFrequent_347 {

    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        HashMap<Integer, Integer> freMap = new HashMap<>();

        for (int num : nums) {
            if (freMap.containsKey(num))
                freMap.put(num, freMap.get(num) + 1);
            else
                freMap.put(num, 1);
        }

        MinHeap heap = new MinHeap(k, freMap);

        for (Integer key : freMap.keySet()) {
            if (heap.size < k) {
                heap.heapAdd(key);
            } else if (freMap.get(key) > freMap.get(heap.peek())) {
                heap.heapPop();
                heap.heapAdd(key);
            }
        }
        for (int i = 0; i < k; i++)
            ans[i] = heap.heapPop();
        return ans;
    }

    class MinHeap {
        int[] heap;
        int capacity;
        int size;
        HashMap<Integer, Integer> freMap;

        public MinHeap(int capacity, HashMap<Integer, Integer> freMap) {
            this.capacity = capacity;
            size = 0;
            this.freMap = freMap;
            heap = new int[capacity];
        }

        public MinHeap(int[] arr, HashMap<Integer, Integer> freMap) {
            capacity = arr.length;
            size = capacity;
            heap = arr;
            this.freMap = freMap;
        }

        public MinHeap(int[] arr, int capacity, int size, HashMap<Integer, Integer> freMap) {
            this.heap = arr;
            this.capacity = capacity;
            this.size = size;
            this.freMap = freMap;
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

        //从底向上 判断是否满足最小堆结构
        public void heapInsert(int[] heap, int index) {
            int parent = (index - 1)/2;
            //最后index = 0; parent = (index-1)/2 也为0 跳出while
            while (freMap.get(heap[index]) < freMap.get(heap[parent])) {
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
                int best = left + 1 < size && freMap.get(heap[left+1]) < freMap.get(heap[left]) ?
                        left+1 : left;
                if (freMap.get(heap[index]) <= freMap.get(heap[best])) break;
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


    public int[] topKFrequent2(int[] nums, int k) {
        // 使用字典，统计每个元素出现的次数，元素为键，元素出现的次数为值
        HashMap<Integer,Integer> map = new HashMap();
        for(int num : nums){
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }
        // 遍历map，用最小堆保存频率最大的k个元素
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return map.get(a) - map.get(b);
            }
        });
        for (Integer key : map.keySet()) {
            if (pq.size() < k) {
                pq.add(key);
            } else if (map.get(key) > map.get(pq.peek())) {
                pq.remove();
                pq.add(key);
            }
        }
        // 取出最小堆中的元素
        int[] ans = new int[k];
        int i = 0;
        while (!pq.isEmpty()) {
            ans[i++] = pq.remove();
        }
        return ans;
    }


    public static void main(String[] args) {
        topKFrequent_347 test = new topKFrequent_347();
        int[] nums = {};
        int k = 3;
        test.topKFrequent(nums, k);
    }
}
