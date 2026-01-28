package leetcode.queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 * 双端队列
 * 可从头和尾进入
 * https://leetcode.cn/problems/design-circular-deque/
 * 641. 设计循环双端队列
 */
public class MyCircularDeque {
    int[] queue;
    int capacity;
    int head;
    int tail;
    int size = 0;

    public MyCircularDeque(int k) {
        this.capacity = k;
        size = 0;
        head = 0;
        tail = 0;
        queue = new int[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    //不满 则能offer
    public boolean insertFront(int value) {
        if (isFull()) return false;

        head = head == 0 ? capacity - 1 : head-1;
        queue[head] = value;
        size++;
        return true;
    }

    //不满 则能offer
    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        queue[tail] = value;
        tail = tail == capacity -1 ? 0 : tail + 1;
        size++;
        return true;
    }

    //不空 则能弹出
    public boolean deleteFront() {
        if (isEmpty()) return false;
        //int ans = queue[head];
        head = head == capacity - 1 ? 0 : head + 1;
        size--;
        return true;
    }

    //不空 则能弹出
    public boolean deleteLast() {
        if (isEmpty()) return false;
        tail = tail == 0 ? capacity - 1 : tail - 1;
        //queue[tail];
        size--;
        return true;
    }

    //不空 则能获取
    public int getFront() {
        if (isEmpty()) return -1;
        return queue[head];
    }

    //不空 则能获取
    public int getRear() {
        if (isEmpty()) return -1;
        int index = tail == 0 ? capacity - 1 : tail -1;
        return queue[index];
    }
}
