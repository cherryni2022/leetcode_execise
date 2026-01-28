package leetcode.queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 */
public class MyQueue {
    int[] queue;
    int capacity;
    int l;
    int r;

    public MyQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        l = 0;
        r = 0;
    }

    public boolean isEmpty() {
        return l == r ? true : false;
    }

    //queue 的内容[l, r)
    public int size() {
        return r - l;
    }

    public void addLast(int value) {

    }

    public void offer(int value) {
        if (r < capacity) {
            queue[r++] = value;
        }
    }

    //返回队列头
    public int peek() {
        return queue[l];
    }

    public int poll() {
        return queue[l++];
    }

    public int tail() {
        return queue[r-1];
    }
}
