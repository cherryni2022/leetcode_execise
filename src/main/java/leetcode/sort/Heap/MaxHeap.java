package leetcode.sort.Heap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-16
 * https://www.nowcoder.com/practice/ed8308a5f0f744fc936bdba78c15f810
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class MaxHeap {

    public static int MAXN = 501;

    public static int[] arr = new int[MAXN];

    public static int n;

    int[] heap;
    int capacity;
    int size;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        size = 0;
        heap = new int[capacity];
    }

    public MaxHeap(int[] arr) {
        capacity = arr.length;
        size = capacity;
        heap = arr;
    }

    public MaxHeap(int[] arr, int capacity, int size) {
        this.heap = arr;
        this.capacity = capacity;
        this.size = size;
    }

    public boolean insert(int value) {
        if (size == capacity)
            return false;
        heap[size++] = value;
        heapInsert(size-1);
        return true;
    }

    public void setSize(int size) {
        this.size = size;
    }

    //向上调整
    public void heapInsert(int index) {
        //任意结点的parent
        int parent = (index - 1)/2;
        //最后index = 0; parent = (index-1)/2 也为0
        while (heap[index] > heap[parent]) {
            swap(index, parent);
            index = parent;
            parent = (index - 1)/2;
        }
    }

    //向下调整, index 位置的数变小了
    public void heapify(int index) {
        int left = index * 2 + 1;
        while (left < size) {
            //left 和right 找最大的孩子
            int best = (left + 1 < size && heap[left] < heap[left+1]) ? left + 1 : left;
            if (heap[index] >= heap[best]) {
                break;
            }
            //heap[index] < heap[best], 需要调整
            swap(best, index);
            index = best;
            left = index * 2 + 1;
        }
    }

    // 从顶到底建立大根堆，O(n * logn)
    // 依次弹出堆内最大值并排好序，O(n * logn)
    // 整体时间复杂度O(n * logn)
    public void heapSort1() {
        int n = size;
        for (int i = 0; i < n; i++) {
            heapInsert(i);
        }
        int size = n;
        while (size > 1) {
            swap(0, --size);
            setSize(size);
            heapify(0);
        }
    }

    // 从底到顶建立大根堆，O(n)
    // 依次弹出堆内最大值并排好序，O(n * logn)
    // 整体时间复杂度O(n * logn)
    public void heapSort2() {

        for (int i = size - 1; i >= 0; i--) {
            heapify(i);
        }
        int size = n;
        while (size > 1) {
            swap(0, --size);
            setSize(size);
            heapify(0);
        }
    }

    public void swap(int x, int y) {
        int tmp = heap[x];
        heap[x] = heap[y];
        heap[y] = tmp;
    }

    //从一个数组build成堆结构
    public void buildHeap() {

    }
    
    public void heapSort() {

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            for (int i = 0; i < n; i++) {
                in.nextToken();
                arr[i] = (int) in.nval;
            }
            // heapSort1为从顶到底建堆然后排序
            // heapSort2为从底到顶建堆然后排序
            // 用哪个都可以
            // heapSort1();
            //heapSort2();
            out.print(arr[0]);
            for (int i = 1; i < n; i++) {
                out.print(" " + arr[i]);
            }
            out.println();
        }
        out.flush();
        out.close();
    }
}
