package leetcode.queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * 尾部加元素,头部弹出
 */
public class MyCircleQueue {
    int[] queue;
    int capacity;
    int head;
    int tail;
    int size = 0;

    public MyCircleQueue(int n) {
        this.capacity = n;
        queue = new int[n];
        size = 0;
        head = 0;
        tail = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public boolean enQueue(int value) {
        if (size < capacity) {
            queue[tail] = value;
            tail = tail == capacity-1 ? 0 : tail+1;
            size++;
            return true;
        }
        return false;
    }

    public int deQueue() {
        int ret = -1;
        if (size > 0) {
            ret = queue[head];
            head = head == capacity - 1 ? 0 : head + 1;
            size--;
        }
        return ret;
    }

    public int peekFirst() {
        int ret = -1;
        if (size > 0) {
            ret = queue[head];
        }
        return ret;
    }

    //加入元素 size < limit: 放尾部, tail++ (回到0)
    public void offer(int value) {
        if (size < capacity) {
            queue[tail] = value;
            tail = (tail+1) % capacity;
            size++;
        }
    }

    //弹出元素 size > 0: 返回头元素, head++
    public int poll() {
        int ret = 0;
        if (size > 0) {
            ret = queue[head];
            head = (head + 1) % capacity;
            size--;
        }
        return ret;
    }
}
