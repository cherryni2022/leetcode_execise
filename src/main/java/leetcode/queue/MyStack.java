package leetcode.queue;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-10-17
 */
public class MyStack {
    int[] stack;
    int capacity;
    int size;

    public MyStack(int capacity) {
        this.capacity = capacity;
        stack = new int[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void push(int value) {
        stack[size++] = value;
    }

    public int pop() {
        return stack[--size];
    }

    public int peek() {
        return stack[size-1];
    }

    public int size() {
        return size;
    }
}
