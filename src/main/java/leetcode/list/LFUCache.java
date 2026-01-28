package leetcode.list;

import java.util.HashMap;
import java.util.TreeSet;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-12-11
 * https://leetcode.cn/problems/lfu-cache/
 * 460. LFU 缓存
 */
public class LFUCache {
    private int capacity;
    private int size;
    private long currTime = 0l;
    private HashMap<Integer, Node> map;
    private TreeSet<Node> tset;

    public class Node {
        int key;
        int val;
        int accessCnt;
        long lastAccessTime;

        Node(int key, int value, long accessTime) {
            this.key = key;
            this.val = value;
            accessCnt = 1;
            lastAccessTime = accessTime;
        }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        map = new HashMap<>();
        tset = new TreeSet<>();
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            tset.remove(node);

            node.accessCnt++;
            node.lastAccessTime = ++currTime;
            //todo 调整 accessCnt+lastAccessTime 的排序
            tset.add(node);
            return node.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            tset.remove(node);
            node.accessCnt++;
            node.lastAccessTime = ++currTime;
            node.val = value;
            tset.add(node);
            //todo 调整 accessCnt+lastAccessTime 的排序
            return;
        } else {
            //todo 判断size < capacity
            if (size >= capacity) {
                //todo evict
                evict();

            }

            size++;
            Node newNode = new Node(key, value, ++currTime);
            map.put(key, newNode);
            tset.add(newNode);
        }
    }

    public boolean evict() {
        Node evictNode = tset.first();
        tset.remove(evictNode);
        map.remove(evictNode.key);
        size--;
        return true;
    }
}
