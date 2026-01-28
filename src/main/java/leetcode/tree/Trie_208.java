package leetcode.tree;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2023-09-13
 */
public class Trie_208 {
    class Node {
        boolean isEnd = false;
        int prefixNum = 0;
        int endNum = 0;
        Node[] childrens = new Node[26];
        int ChildNum = 0;
        public Node() {}
        public void setIsEnd(boolean isEnd) {
            this.isEnd = isEnd;
        }
    }

    Node root;

    public Trie_208() {
        root = new Node();
    }

    public void insert(String word) {
        if (word == null || word.length() == 0)
            return;
        Node curr = root;

        int index = 0;
        while (index < word.length()) {
            int childIdx = word.charAt(index) - 'a';
            if(curr.childrens[childIdx] != null) {
                //curr.prefixNum++;
            } else {
                Node newNode = new Node();
                //newNode.prefixNum++;
                curr.childrens[childIdx] = newNode;
                curr.ChildNum++;
            }
            curr = curr.childrens[childIdx];
            curr.prefixNum++;
            index++;
        }
        curr.setIsEnd(true);
        curr.endNum++;
    }

    public boolean search(String word) {
        if (word == null || word.length() == 0)
            return false;

        Node curr = root;

        int index = 0;
        while (index < word.length()) {
            int childIdx = word.charAt(index) - 'a';
            if(curr.childrens[childIdx] != null) {
                curr = curr.childrens[childIdx];
                index++;
            } else {
                return false;
            }
        }
        return curr.isEnd;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.length() == 0)
            return false;

        Node curr = root;

        int index = 0;
        while (index < prefix.length()) {
            int childIdx = prefix.charAt(index) - 'a';
            if(curr.childrens[childIdx] != null) {
                curr = curr.childrens[childIdx];
                index++;
            } else {
                return false;
            }
        }
        return true;
    }

    public Node searchPrefix(String prefix) {
        if (prefix == null || prefix.length() == 0)
            return null;
        int index = 0;
        Node curr = root;
        while (index < prefix.length()) {
            int childIdx = prefix.charAt(index) - 'a';
            if(curr.childrens[childIdx] != null) {
                curr = curr.childrens[childIdx];
                index++;
            } else {
                return null;
            }
        }
        return curr;
    }

    public void delete(String word) {
        if (word == null || word.length() == 0)
            return;
        int index = 0;
        Node curr = root;
        while (index < word.length()) {
            int childIdx = word.charAt(index) - 'a';
            if(curr.childrens[childIdx] != null) {
                curr = curr.childrens[childIdx];
                index++;
            } else {
                //没找到就不delete了
                return;
            }
        }
        //如果不是end 则不能删
        if (!curr.isEnd) {
            return;
        }
        if (curr.endNum > 1) {
            curr.endNum--;
        } else {
            //endNum==1, 判断是否有child
            if (curr.ChildNum > 0) {
                curr.endNum--;
                return;
            } else {
                //此时应该往上找到第一个prefixNum=1 node 就可以删
            }
        }
    }

    public static void main(String[] args) {
        Trie_208 trie = new Trie_208();
        trie.insert("apple");
        boolean res1 = trie.search("apple");   // 返回 True
        boolean res2 = trie.search("app");     // 返回 False
        boolean res3 = trie.startsWith("app"); // 返回 True
        trie.insert("app");
        boolean res4 = trie.search("app");     // 返回 True
        System.out.println(res1 + ", " + res2 + ", " + res3 + ", " + res4);
    }
}
