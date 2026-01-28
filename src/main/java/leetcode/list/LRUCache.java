package leetcode.list;

import java.util.HashMap;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-11-30
 * https://leetcode.cn/problems/lru-cache/description/
 * 146. LRU 缓存
 * 请你设计并实现一个满足  LRU (最近最少使用) 缓存 约束的数据结构。
 * 实现 LRUCache 类：
 * LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
 * int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
 * void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组 key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。
 * 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
 */
public class LRUCache {

    private int capacity;
    private int size;
    private ListNode head;
    private ListNode tail;
    private HashMap<Integer, ListNode> map;

    public class ListNode {
        int key;
        int val;
        ListNode next;
        ListNode pre;
        ListNode(int key, int value) {
            this.key = key;
            this.val = value;
            next = null;
            pre = null;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.head = null;
        this.tail = null;
        this.map = new HashMap<>();
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            //调整到 链表头部
            ListNode node = map.get(key);
            adjustToHead(node);
            return node.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            //size不加, 更新value, 更新链表
            ListNode node = map.get(key);
            node.val = value;
            //调整链表的node 到 链表头
            adjustToHead(node);
        } else {
            //if (size == capacity) 逐出最久未使用的node,再添加
            if (size == capacity) {
                //逐出最久未使用的node,再添加
                map.remove(tail.key);
                ListNode pre = tail.pre;
                if (pre != null) {
                    pre.next = null;
                    tail.pre = null;
                }

                tail = pre;
                size--;

            }
            ListNode node = addNewNode(key, value);
            map.put(node.key, node);
        }
    }

    public ListNode addNewNode(int key, int value) {
        //size < capacity, 链表添加node, put到map, size++
        ListNode newNode = new ListNode(key, value);
        if (size == 0) {
            //head=null,tail=null
            head = newNode;
            tail = newNode;
            size++;
        } else {
            //加到链表头
            ListNode currHead = head;
            currHead.pre = newNode;
            newNode.next = currHead;
            head = newNode;
            size++;
        }
        return newNode;
    }

    public void adjustToHead(ListNode node) {
        if (node != head) {
            ListNode preNode = node.pre;
            ListNode nextNode = node.next;
            if (preNode != null) preNode.next = nextNode;
            if (nextNode != null) nextNode.pre = preNode;
            if (tail == node)
                tail = preNode;

            //调整到head
            ListNode currHead = head;
            node.pre = null;
            node.next = currHead;
            currHead.pre = node;
            head = node;
        }
    }

    public static void main(String[] args) {
        int capacity = 100;
        LRUCache cache = new LRUCache(capacity);
        int param_1 = cache.get(1);
        cache.put(1, 100);
    }
}
